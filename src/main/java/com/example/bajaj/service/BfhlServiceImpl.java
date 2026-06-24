package com.example.bajaj.service;

import com.example.bajaj.dto.RequestDTO;
import com.example.bajaj.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;

        StringBuilder letters = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);

                sum += num;

                if (num % 2 == 0) {
                    even.add(item);
                } else {
                    odd.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                letters.append(item);

            } else {

                special.add(item);
            }
        }

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        response.setUser_id("ragni_nagpal_27032005");
        response.setEmail("ragni2267.be23@chitkara.edu.in");
        response.setRoll_number("2310992267");

        response.setOdd_numbers(odd);
        response.setEven_numbers(even);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(buildConcatString(letters.toString()));

        return response;
    }

    private String buildConcatString(String input) {

        String reversed =
                new StringBuilder(input).reverse().toString();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            if (i % 2 == 0) {
                result.append(Character.toUpperCase(reversed.charAt(i)));
            } else {
                result.append(Character.toLowerCase(reversed.charAt(i)));
            }
        }

        return result.toString();
    }
}