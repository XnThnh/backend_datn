package com.example.QLNH.dao;

import com.example.QLNH.model.NhaHang;
import com.example.QLNH.repository.NhaHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NhaHangDAO {

    @Autowired
    private NhaHangRepository nhaHangRepository;
    public void save(NhaHang nhaHang){
        nhaHangRepository.save(nhaHang);
    }
    public Optional<NhaHang> getNhaHang(String firebaseUID){
        return nhaHangRepository.findByFirebaseUID(firebaseUID);
    }
    public List<NhaHang> getAll(){
        List<NhaHang> list = new ArrayList<>();
        Streamable.of(nhaHangRepository.findAll())
                .forEach(list::add);
        return list;
    }
    public NhaHang layNhaHangTheoID(int id){
        if(nhaHangRepository.findById(id).isPresent()){
            return nhaHangRepository.findById(id).get();
        }
        else return null;
    }
}
