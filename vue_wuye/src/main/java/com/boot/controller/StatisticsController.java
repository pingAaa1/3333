package com.boot.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.boot.entity.Charge;
import com.boot.entity.Complains;
import com.boot.entity.Repair;
import com.boot.service.AdminService;
import com.boot.service.BuildsService;
import com.boot.service.ChargeService;
import com.boot.service.ComplainsService;
import com.boot.service.ParksService;
import com.boot.service.RepairService;
import com.boot.service.UsersService;

@RestController
@RequestMapping(value = "/statistics", produces = "application/json; charset=utf-8")
@CrossOrigin
public class StatisticsController extends BaseController {

	@Autowired
	private AdminService adminService;
	@Autowired
	private UsersService usersService;
	@Autowired
	private BuildsService buildsService;
	@Autowired
	private RepairService repairService;
	@Autowired
	private ChargeService chargeService;
	@Autowired
	private ComplainsService complainsService;
	@Autowired
	private ParksService parksService;

	/**
	 * 获取系统统计数据
	 */
	@GetMapping(value = "getStatistics.action")
	@ResponseBody
	public Map<String, Object> getStatistics() {
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			// 基础数据统计
			int adminCount = this.adminService.getAllAdmin().size();
			int usersCount = this.usersService.getAllUsers().size();
			int buildsCount = this.buildsService.getAllBuilds().size();
			int repairCount = this.repairService.getAllRepair().size();
			int chargeCount = this.chargeService.getAllCharge().size();
			int complainsCount = this.complainsService.getAllComplains().size();
			int parksCount = this.parksService.getAllParks().size();

			// 待缴费统计（状态为"欠费"或空）
			List<Charge> allChargeList = this.chargeService.getAllCharge();
			int pendingChargeCount = 0;
			double pendingChargeTotal = 0.0;
			int paidChargeCount = 0;
			double paidChargeTotal = 0.0;
			
			for (Charge charge : allChargeList) {
				String status = charge.getStatus();
				if (status == null || status.isEmpty() || "欠费".equals(status)) {
					// 待缴费
					pendingChargeCount++;
					try {
						if (charge.getTotal() != null && !charge.getTotal().isEmpty()) {
							pendingChargeTotal += Double.parseDouble(charge.getTotal());
						}
					} catch (Exception e) {
						// 忽略转换错误
					}
				} else if ("已缴费".equals(status)) {
					// 已缴费
					paidChargeCount++;
					try {
						if (charge.getTotal() != null && !charge.getTotal().isEmpty()) {
							paidChargeTotal += Double.parseDouble(charge.getTotal());
						}
					} catch (Exception e) {
						// 忽略转换错误
					}
				}
			}

			// 待报修统计（状态为"待维修"或空）
			List<Repair> allRepairList = this.repairService.getAllRepair();
			int pendingRepairCount = 0;
			int completedRepairCount = 0;
			
			for (Repair repair : allRepairList) {
				String status = repair.getStatus();
				if (status == null || status.isEmpty() || "待维修".equals(status)) {
					// 待维修
					pendingRepairCount++;
				} else if ("确认维修".equals(status)) {
					// 已完成
					completedRepairCount++;
				}
			}

			// 待处理意见反馈统计（状态为"未回复"或空）
			List<Complains> allComplainsList = this.complainsService.getAllComplains();
			int pendingComplainsCount = 0;
			int processedComplainsCount = 0;
			
			for (Complains complains : allComplainsList) {
				String status = complains.getStatus();
				if (status == null || status.isEmpty() || "未回复".equals(status)) {
					// 待处理
					pendingComplainsCount++;
				} else if ("已回复".equals(status)) {
					// 已处理
					processedComplainsCount++;
				}
			}

			// 返回统计数据
			map.put("adminCount", adminCount);
			map.put("usersCount", usersCount);
			map.put("buildsCount", buildsCount);
			map.put("repairCount", repairCount);
			map.put("chargeCount", chargeCount);
			map.put("complainsCount", complainsCount);
			map.put("parksCount", parksCount);

			// 缴费相关统计
			map.put("pendingChargeCount", pendingChargeCount);
			map.put("pendingChargeTotal", String.format("%.2f", pendingChargeTotal));
			map.put("paidChargeCount", paidChargeCount);
			map.put("paidChargeTotal", String.format("%.2f", paidChargeTotal));

			// 报修相关统计
			map.put("pendingRepairCount", pendingRepairCount);
			map.put("completedRepairCount", completedRepairCount);

			// 意见反馈相关统计
			map.put("pendingComplainsCount", pendingComplainsCount);
			map.put("processedComplainsCount", processedComplainsCount);

			map.put("success", true);
		} catch (Exception e) {
			map.put("success", false);
			map.put("message", "获取统计信息失败：" + e.getMessage());
			e.printStackTrace();
		}
		return map;
	}

	/**
	 * 获取趋势统计数据（最近30天）
	 */
	@GetMapping(value = "getTrendStatistics.action")
	@ResponseBody
	public Map<String, Object> getTrendStatistics() {
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar calendar = Calendar.getInstance();
			List<String> dateList = new ArrayList<String>();
			List<Integer> repairList = new ArrayList<Integer>();
			List<Integer> chargeList = new ArrayList<Integer>();
			List<Integer> complainsList = new ArrayList<Integer>();
			List<Integer> usersList = new ArrayList<Integer>();

			// 获取最近30天的日期
			for (int i = 29; i >= 0; i--) {
				calendar.setTime(new java.util.Date());
				calendar.add(Calendar.DAY_OF_MONTH, -i);
				String dateStr = sdf.format(calendar.getTime());
				dateList.add(dateStr);

				// 统计当天的报修数量
				Repair repair = new Repair();
				repair.setAddtime(dateStr);
				int repairCount = this.repairService.getRepairByCond(repair).size();
				repairList.add(repairCount);

				// 统计当天的收费数量
				Charge charge = new Charge();
				charge.setAddtime(dateStr);
				int chargeCount = this.chargeService.getChargeByCond(charge).size();
				chargeList.add(chargeCount);

				// 统计当天的意见反馈数量
				Complains complains = new Complains();
				complains.setAddtime(dateStr);
				int complainsCount = this.complainsService.getComplainsByCond(complains).size();
				complainsList.add(complainsCount);

				// 统计当天的用户注册数量
				com.boot.entity.Users users = new com.boot.entity.Users();
				users.setAddtime(dateStr);
				int usersCount = this.usersService.getUsersByCond(users).size();
				usersList.add(usersCount);
			}

			map.put("dateList", dateList);
			map.put("repairList", repairList);
			map.put("chargeList", chargeList);
			map.put("complainsList", complainsList);
			map.put("usersList", usersList);
			map.put("success", true);
		} catch (Exception e) {
			map.put("success", false);
			map.put("message", "获取趋势统计信息失败：" + e.getMessage());
			e.printStackTrace();
		}
		return map;
	}

	/**
	 * 获取最近7天的统计数据（用于首页展示）
	 */
	@GetMapping(value = "getRecentStatistics.action")
	@ResponseBody
	public Map<String, Object> getRecentStatistics() {
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar calendar = Calendar.getInstance();
			List<String> dateList = new ArrayList<String>();
			List<Integer> repairList = new ArrayList<Integer>();
			List<Integer> chargeList = new ArrayList<Integer>();
			List<Double> chargeAmountList = new ArrayList<Double>();

			// 获取最近7天的日期
			for (int i = 6; i >= 0; i--) {
				calendar.setTime(new java.util.Date());
				calendar.add(Calendar.DAY_OF_MONTH, -i);
				String dateStr = sdf.format(calendar.getTime());
				dateList.add(dateStr.substring(5)); // 只取月-日

				// 统计当天的报修数量
				Repair repair = new Repair();
				repair.setAddtime(dateStr);
				int repairCount = this.repairService.getRepairByCond(repair).size();
				repairList.add(repairCount);

				// 统计当天的收费数量和金额
				Charge charge = new Charge();
				charge.setAddtime(dateStr);
				List<Charge> chargeListByDate = this.chargeService.getChargeByCond(charge);
				chargeList.add(chargeListByDate.size());
				
				double dayTotal = 0.0;
				for (Charge c : chargeListByDate) {
					try {
						if (c.getTotal() != null && !c.getTotal().isEmpty()) {
							dayTotal += Double.parseDouble(c.getTotal());
						}
					} catch (Exception e) {
						// 忽略转换错误
					}
				}
				chargeAmountList.add(dayTotal);
			}

			map.put("dateList", dateList);
			map.put("repairList", repairList);
			map.put("chargeList", chargeList);
			map.put("chargeAmountList", chargeAmountList);
			map.put("success", true);
		} catch (Exception e) {
			map.put("success", false);
			map.put("message", "获取最近统计信息失败：" + e.getMessage());
			e.printStackTrace();
		}
		return map;
	}
}

