package com.mouad.Gcomm.Controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mouad.Gcomm.Service.CommercialTsService;

@RestController
@RequestMapping
public class TsCmdController {
	
	@Autowired
    CommercialTsService CTS;

	@PostMapping("add/{codeCmd}/{client}/{codePdt}/{qteCmd}/{dateCmd}")
	public String AddTsCmd(@PathVariable int codeCmd, @PathVariable String client, @PathVariable int codePdt , @PathVariable int qteCmd, @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateCmd
) {
		CTS.ajouterTsCommand(codeCmd, client, codePdt, qteCmd, dateCmd);
		return "Command ajouter avec success: "+ codeCmd;
		
	}
}
