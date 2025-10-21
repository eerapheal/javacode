package com.swing.tutorial;

import java.util.Arrays;

class AddNum {
	int no;
    private String name;
    Double mark;
	public int getNo() {
		return no;
	}
	
	public void setNo(int no) {
		this.no = no;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Double getMark() {
		return mark;
	}
	public void setMark(Double mark) {
		this.mark = mark;
	}


}

public class CreateClass {

	public static void main(String[] args) {
		AddNum obj1 = new AddNum();
//		AddNum obj2 = new AddNum();
//		AddNum obj3 = new AddNum();
		
		 obj1.setName("ralph");
		 obj1.setNo(1);
		 obj1.setMark(9.8);
		 
		 String r = obj1.getName();
		 int b = obj1.getNo();
		 Double d = obj1.getMark();
		 
		System.out.println(b + " " + r + " : " + d);
		
//		AddNum.show1( obj1);
	}

}
