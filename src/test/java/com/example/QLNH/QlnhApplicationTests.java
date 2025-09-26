package com.example.QLNH;

import com.example.QLNH.dao.BanDAO;
import com.example.QLNH.dao.DanhMucDAO;
import com.example.QLNH.dao.NhaHangDAO;
import com.example.QLNH.dao.NhanVienDao;
import com.example.QLNH.model.Ban;
import com.example.QLNH.model.DanhMuc;
import com.example.QLNH.model.NhaHang;
import com.example.QLNH.model.NhanVien;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class QlnhApplicationTests {

//	@Test
//	void contextLoads() {
//	}
	@Autowired
	private NhaHangDAO nhaHangDAO;
	@Autowired
	private NhanVienDao nhanVienDao;
	@Autowired
	private DanhMucDAO danhMucDAO;
	@Autowired
	private BanDAO banDao;
	@Test
	void add(){
		NhaHang nhaHang = nhaHangDAO.getNhaHang("57EFNvLMebc37tSCsGYov7eXxmf2").get();
//		nhanVienDao.add(new NhanVien(0,"abc","a",123,"Nhân Viên","nv1@gmail.com",
//				"123456", "",nhaHang));

//		danhMucDAO.themDanhMuc(new DanhMuc(0,"Cơm",nhaHang));
//		danhMucDAO.themDanhMuc(new DanhMuc(0,"Bún",nhaHang));
//		danhMucDAO.themDanhMuc(new DanhMuc(0,"Nem nướng",nhaHang));

		banDao.themBan(new Ban(0,"Bàn 1",5,nhaHang));
		banDao.themBan(new Ban(0,"Bàn 2",10,nhaHang));
		banDao.themBan(new Ban(0,"Bàn 3",5,nhaHang));


	}
	@Test
	void getALl(){
		System.out.println(nhaHangDAO.getAll());
	}
}
