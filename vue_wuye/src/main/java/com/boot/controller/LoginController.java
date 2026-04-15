package com.boot.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.boot.entity.Admin;
import com.boot.entity.Users;
import com.boot.service.AdminService;
import com.boot.service.UsersService;

@RestController //定义为控制器 返回JSON类型数据
@RequestMapping(value = "/login", produces = "application/json; charset=utf-8")// 设置路径
@CrossOrigin // 允许从不同的域访问其资源
public class LoginController extends BaseController {

	// @Autowired的作用是自动注入依赖的ServiceBean
	@Autowired
	private AdminService adminService;

	@Autowired
	private UsersService usersService;

	// 管理员登录
	@PostMapping(value = "login.action")
	@ResponseBody // 将java对象转为json格式的数据
	public Map<String, Object> login(@RequestBody String jsonStr) {
		Map<String, Object> map = new HashMap<String, Object>();
		JSONObject obj = JSONObject.parseObject(jsonStr);
		String username = obj.getString("username");
		String password = obj.getString("password");
		Admin adminEntity = new Admin();
		adminEntity.setUsername(username);
		List<Admin> adminlist = this.adminService.getAdminByCond(adminEntity);
		if (adminlist.size() == 0) {
			map.put("success", false);
			map.put("message", "用户名不存在");
		} else {
			Admin admin = adminlist.get(0);
			if (password.equals(admin.getPassword())) {
				map.put("success", true);
				map.put("message", "登录成功");
				map.put("adminid", admin.getAdminid());
				map.put("adminname", admin.getUsername());
				map.put("realname", admin.getRealname());
				map.put("role", "管理员");
			} else {
				map.put("success", false);
				map.put("message", "密码错误");
			}
		}
		return map;
	}

	// 社区用户登录
	@PostMapping(value = "userLogin.action")
	@ResponseBody
	public Map<String, Object> userLogin(@RequestBody String jsonStr) {
		Map<String, Object> map = new HashMap<String, Object>();
		JSONObject obj = JSONObject.parseObject(jsonStr);
		String username = obj.getString("username");
		String password = obj.getString("password");
		Users userEntity = new Users();
		userEntity.setUsername(username);
		userEntity.setPassword(password);
		List<Users> userlist = this.usersService.getUsersByLogin(userEntity);
		if (userlist.size() == 0) {
			// 检查用户名是否存在但状态不对
			Users checkUser = new Users();
			checkUser.setUsername(username);
			List<Users> byName = this.usersService.getUsersByLike(checkUser);
			if (byName.size() == 0) {
				map.put("success", false);
				map.put("message", "用户名不存在");
			} else {
				Users u = byName.get(0);
				if ("待审核".equals(u.getStatus())) {
					map.put("success", false);
					map.put("message", "账号正在审核中，请耐心等待");
				} else if ("已拒绝".equals(u.getStatus())) {
					map.put("success", false);
					map.put("message", "账号审核未通过，请联系管理员");
				} else {
					map.put("success", false);
					map.put("message", "密码错误");
				}
			}
		} else {
			Users user = userlist.get(0);
			map.put("success", true);
			map.put("message", "登录成功");
			map.put("usersid", user.getUsersid());
			map.put("username", user.getUsername());
			map.put("realname", user.getRealname());
			map.put("usertype", user.getUsertype());
		}
		return map;
	}

	// 管理员退出登录
	@GetMapping("exit.action")
	@ResponseBody // 将java对象转为json格式的数据
	public Map<String, Object> exit() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("success", true);
		return map;
	}

}










