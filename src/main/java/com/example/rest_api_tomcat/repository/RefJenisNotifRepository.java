package com.example.rest_api_tomcat.repository;

import com.example.rest_api_tomcat.config.GlobalException;
import com.example.rest_api_tomcat.config.Koneksi;
import com.example.rest_api_tomcat.config.Koneksi.QueryCode;
import com.example.rest_api_tomcat.model.RefJenisNotif;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RefJenisNotifRepository {

    // Tambahkan dsName DI SINI
    private final String dsName = "jdbc/dbMobile";  

    public List<RefJenisNotif> findAll() throws GlobalException {

        Koneksi con = new Koneksi(dsName);
        List<RefJenisNotif> list = new ArrayList<>();

        try {
            // Stored procedure tanpa parameter
            con.initQuery("EXEC usp_coba_get_ref_jenis_notif", QueryCode.CALL_SELECT);

            con.runQuery();

            while (con.nextResult()) {
                list.add(new RefJenisNotif(
                        con.getLong("KdJnsNotif"),
                        con.getString("Ket")
                ));
            }

        } finally {
            con.close();
        }

        return list;
    }
    
    public Long save(RefJenisNotif refJenisNotif) throws GlobalException {
        Koneksi con = new Koneksi(dsName);
        Long newId = null;

        try {
        	con.initQuery("EXEC usp_coba_add_ref_jenis_notif ?", QueryCode.CALL_SELECT);

            con.setString(1, refJenisNotif.getKet());

            con.runQuery();
            if (con.nextResult()) {
                newId = con.getLong("NewId");
            }

        } finally {
            con.close();
        }

        return newId;
    }
    public int update(Long id, RefJenisNotif ref) throws GlobalException {
        Koneksi con = new Koneksi(dsName);

        try {
            
            con.initQuery("EXEC usp_coba_update_ref_jenis_notif ?, ?", QueryCode.CALL_UPDATE);

            con.setInt(1, id.intValue());      
            con.setString(2, ref.getKet());    

            con.runQuery();
            return 1; // berhasil

        } finally {
            con.close();
        }
    }
    public int delete(Long id) throws GlobalException {

        Koneksi con = new Koneksi(dsName);

        try {
            con.initQuery("EXEC usp_coba_delete_ref_jenis_notif ?", QueryCode.CALL_SELECT);
            con.setInt(1, id.intValue());

            con.runQuery();

            if (con.nextResult()) {
                int affected = con.getInt("AffectedRows");
                return affected;
            } else {
                return 0;
            }

        } finally {
            con.close();
        }
    }





}
