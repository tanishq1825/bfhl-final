package com.example.bfhl.service;

import com.example.bfhl.dto.BfhlRequest;
import com.example.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "tanishq_choudhary_25072004"; 
    private static final String EMAIL = "tanishqchoudhary231247@acropolis.in";
    private static final String ROLL_NUMBER = "0827CS231270";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        BfhlResponse response = new BfhlResponse();
        response.setUserId(USER_ID);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);

        if (request == null || request.getData() == null) {
            response.setSuccess(false);
            return response;
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        
        int sum = 0;
        StringBuilder allAlphabeticChars = new StringBuilder();

        for (String item : request.getData()) {
            if (item == null || item.isEmpty()) continue;

            if (item.matches("-?\\d+")) { 
                int num = Integer.parseInt(item);
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
                sum += num;
            } else if (item.matches("[a-zA-Z]+")) { 
                alphabets.add(item.toUpperCase());
                allAlphabeticChars.append(item);
            } else { 
                specialCharacters.add(item);
            }
        }

        String reversedStr = allAlphabeticChars.reverse().toString();
        StringBuilder concatResult = new StringBuilder();
        
        for (int i = 0; i < reversedStr.length(); i++) {
            char c = reversedStr.charAt(i);
            if (i % 2 == 0) {
                concatResult.append(Character.toUpperCase(c));
            } else {
                concatResult.append(Character.toLowerCase(c));
            }
        }

        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcatString(concatResult.toString());
        response.setSuccess(true);

        return response;
    }
}