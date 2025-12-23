package com.Service;

import java.sql.SQLException;

import com.dao.StudentDao;

public class StudentService {
	public void insertData() throws Exception {
		StudentDao sd=new StudentDao();
		sd.insertData();
	}
	public void deleteData() throws Exception {
		StudentDao sd=new StudentDao();
		sd.deleteData();
	}
public void getAllRecord() throws Exception {
	StudentDao sd=new StudentDao();
	sd.getAllRecord();
}
public void updateData() throws Exception {
	StudentDao sd=new StudentDao();
	sd.updateData();
}

public void getSingleRecord()throws Exception {
	StudentDao sd=new StudentDao();
	sd.getSingleRecord();
}
}
