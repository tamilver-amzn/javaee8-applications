/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.acme.acmepools.utility;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Base64;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

/**
 *
 * @author Juneau
 */
@Named
@RequestScoped
public class CreditLimitEncryptor {
    public static final String DEFAULT_ENCODING = "UTF-8"; 
    static Base64.Encoder enc = Base64.getEncoder();
    static Base64.Decoder dec = Base64.getDecoder();

    public String base64encode(String text) {
        try {
            return enc.encodeToString(text.getBytes(DEFAULT_ENCODING));
        } catch (UnsupportedEncodingException e) {
            return null;
        }
    }

    public String base64decode(String text) {
        try {
            return new String(dec.decode(text), DEFAULT_ENCODING);
        } catch (IOException e) {
            return null;
        }
    }
}
