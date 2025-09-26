package com.example.QLNH.dao;

import com.example.QLNH.model.Ban;
import com.example.QLNH.repository.BanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BanDAO {

    @Autowired
    private BanRepository banRepository;

    public List<Ban> getAllBanByMaNH(int maNH){
        return banRepository.findAllByNhaHang_MaNH(maNH);
    }

    public Ban themBan(Ban ban){
        return banRepository.save(ban);
    }

    public Ban capNhatBan(Ban ban){
        return banRepository.save(ban);
    }

    public void xoaBan(int maBan){
        banRepository.deleteById(maBan);
    }
}
