package com.rishu.cls;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RetController {
	 RetvalsRepository rv;

	 public RetController(RetvalsRepository rv) {
		super();
		this.rv = rv;
	 }
	 
	 
	 
	 @GetMapping("/recieve")
	 public String retMyVal() {
		 String jj="";
		 Retvals ra= rv.findById(1).
				 orElseThrow(() -> new RuntimeException("retvals not found"));
		 jj=ra.getValsent()+"sent by"+ra.getSname();
		 return jj;
		 
		 
	 }

}
