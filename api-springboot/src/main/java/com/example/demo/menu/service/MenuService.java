package com.example.demo.menu.service;

import com.example.demo.menu.entity.Menu;
import com.example.demo.menu.mapper.MenuMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 菜单服务类
 */
@Service
public class MenuService {
    private static final Logger logger = LoggerFactory.getLogger(MenuService.class);

    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Menu> findAll() {
        return menuMapper.findAll();
    }

    public List<Menu> findPermissionNull() {
        return menuMapper.findPermissionNull();
    }
}
