package com.mouad.Gcomm.Service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mouad.Gcomm.Entity.Tous_commandes;
import com.mouad.Gcomm.Repository.Gcom_TscmdRepository;

@Service
public class CommercialTsService {

    @Autowired
    private Gcom_TscmdRepository gcomRepo;

    public String ajouterTsCommand(int codeCmd, String client, int codePdt, int qteCmd, Date dateCmd) {
        Tous_commandes t1 = new Tous_commandes(codeCmd, client, codePdt, qteCmd, dateCmd);
        gcomRepo.save(t1);
        return "Ts command ajoutée avec succès";

    }
}
