package org.example.web.user;

import com.google.common.collect.Lists;
import org.example.dao.OrderRepository;
import org.example.dao.UserRepository;
import org.example.entity.Order;
import org.example.entity.Role;
import org.example.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import javax.annotation.Resource;
import java.util.*;

/**
 * @author 1yong
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Resource
    private UserRepository userRepository;


    @Autowired
    private OrderRepository orderRepository;

    /**
     * http://127.0.0.1:8080/api/user/addOrder
     *
     * @return
     */
    @GetMapping("/addOrder")
    List<Order> addOrder() {
        List<Order> list = Lists.newArrayList();
        for (long i = 1; i < 10001; i++) {
            Long id = i;
            String name = "测试" + i + "_" + new Date().getTime();
            String type = "订单" + i;
            int userId = (int) i;
            Order order = new Order(id, name, type, userId, new Date());
            orderRepository.save(order);
            list.add(order);
        }
        return list.subList(0, 100);
    }


    @GetMapping("/add")
    public User add() {
        //Save the list of users to the database
        return userRepository.save(new User(1L, "a", "123456", new Role(1L, "admin")));
    }

    /**
     * 添加
     *
     * @return
     */
    @GetMapping("/addBatch")
    public Iterable<User> addBatch() {
        //Create a list of users
        List<User> list = new ArrayList<>();
        //Add users to the list
        for (long i = 1; i < 1000; i++) {
            list.add(new User(i, "a" + i, "123456_" + i, new Role(1L, "admin")));
        }
        //Save the list of users to the database
        return userRepository.saveAll(list);
    }


    /**
     * 保存
     *
     * @param name
     * @param id
     * @return
     */
    @GetMapping("/add/{id}/{name}")
    public User save(@PathVariable String name, @PathVariable Long id) {
        //Save a new user to the database
        return this.userRepository.save(new User(id, name, "123456", new Role(1l, "admin")));
    }


    /**
     * 更新
     *
     * @param name
     * @param id
     * @return
     */
    @GetMapping("/update/{id}/{name}")
    public User update(@PathVariable String name, @PathVariable Long id) {
        //Find the user in the database
        Optional<User> result = userRepository.findById(id);
        //查询结果为空时返回404,抛出的是响应状态异常
        //Query results are empty when the user does not exist, and an exception is thrown
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "the user does not exists");
        }
        //Update the user
        User user = this.userRepository.save(new User(id, name, "123456", new Role(1l, "admin")));
        //Return the updated user
        return user;
    }

    /**
     * 查询所有
     *
     * @return
     */
    @GetMapping
    public Iterable<User> findAll() {
        return userRepository.findAll();
    }

    //根据用户名查询用户
    @GetMapping("/{name}")
    public User findByName(@PathVariable String name) {
        //根据用户名查询用户
        User result = userRepository.findByName(name);
        //查询结果为空时返回404,抛出的是响应状态异常
        if (result == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "the user does not exists");
        }
        return result;
    }

    /**
     * @param name
     * @param password
     * @return
     */
    @GetMapping("/{name}/{password}")
    public User findByNameAndPassword(@PathVariable String name, @PathVariable String password) {
        //根据用户名查询用户
        User result = userRepository.findByNameAndPassword(name, password);
        //查询结果为空时返回404,抛出的是响应状态异常
        if (result == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "the user does not exists");
        }
        return result;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        this.userRepository.deleteById(id);
        return "删除id为" + id + "这条数据成功!";
    }
}
