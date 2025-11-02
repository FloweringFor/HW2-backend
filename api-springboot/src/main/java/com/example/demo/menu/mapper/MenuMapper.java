package com.example.demo.menu.mapper;

import com.example.demo.menu.entity.Menu;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 菜单数据访问接口
 */
@Mapper
public interface MenuMapper {

    // admin查找所有菜单选项
    List<Menu> findAll();

    // 普通用户
    List<Menu> findPermissionNull();
}
