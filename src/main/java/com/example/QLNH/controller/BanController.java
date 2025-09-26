package com.example.QLNH.controller;

import com.example.QLNH.dao.BanDAO;
import com.example.QLNH.model.Ban;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ban")
public class BanController {

    @Autowired
    private BanDAO banDAO;

    @GetMapping("/{maNH}")
    public List<Ban> getAllBanByNH(@PathVariable int maNH){
        return banDAO.getAllBanByMaNH(maNH);
    }

    @PostMapping("/them")
    public Ban themBan(@RequestBody Ban ban){
        return banDAO.themBan(ban);
    }

    @PutMapping("/sua")
    public Ban suaBan(@RequestBody Ban ban){
        return banDAO.capNhatBan(ban);
    }
    @DeleteMapping("/xoa/{maBan}")
    public void xoaBan(@PathVariable int maBan){
        banDAO.xoaBan(maBan);
    }
}
