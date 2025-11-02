package com.example.demo.menu.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.menu.entity.Menu;
import com.example.demo.menu.service.MenuService;
import com.example.demo.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 菜单控制器
 */
@RestController
@RequestMapping("/api/v1/menus")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 获取菜单列表
     */
    @GetMapping
    public ApiResponse<List<Menu>> getMenus(HttpServletRequest request) {
        try{
            String token = request.getHeader("Authorization").replace("Bearer ", "");
            String username = jwtUtil.getUsernameFromToken(token);
            Long userId = jwtUtil.getUserIdFromToken(token);
            if (userId == 1) {
                return ApiResponse.ok(menuService.findAll());
            }
            return ApiResponse.ok(menuService.findPermissionNull());
        } catch (Exception e) {
            return ApiResponse.fail(500, "获取菜单失败: " + e.getMessage());
        }

    }

}
