package com.fpoly.news.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;

public interface ControllerInterface<Req, Res> {
    
    void checkAll(Req request, Res response) throws ServletException, IOException;
    void uncheckAll(Req request, Res response) throws ServletException, IOException;
    void create(Req request, Res response) throws ServletException, IOException;
    void update(Req request, Res response) throws ServletException, IOException;
    void delete(Req request, Res response) throws ServletException, IOException;
    void search(Req request, Res response) throws ServletException, IOException;
    default boolean digitFouned(String str) {
	boolean founded = false;
	for (char c : str.toCharArray()) {
	    if (Character.isDigit(c)) {
		founded = true;
		break;
	    }
	}
	return founded;
    }
    default String autoGenerateId(String lastId) {
	String charr = lastId.substring(0, 1);
	int digit = Integer.parseInt(lastId.substring(1));
	digit++;
	if (digit < 10) {
	    return charr + "00" + digit;
	} else if (digit >= 10 && digit < 100) {
	    return charr + "0" + digit;
	} else {
	    return charr + digit;
	}
    }
}
