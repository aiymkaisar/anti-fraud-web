package com.example.practice3.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class PhoneValidationService {
    private static final Logger logger = LoggerFactory.getLogger(PhoneValidationService.class);


    private static final String API_KEY = "be5ac67b1538365cff3ee36f2c0da2ed";
    private static final String API_URL = "http://apilayer.net/api/validate?access_key=" + API_KEY;

    public String validatePhoneNumber(String phoneNumber, String lang) {
        logger.info("Началась проверка номера: {}", phoneNumber);

        if (phoneNumber == null || phoneNumber.isBlank()) {
            logger.warn("Получен пустой номер");
            return switch (lang) {
                case "en" -> "Phone number is empty.";
                case "kz" -> "Нөмір бос.";
                default -> "Номер пуст.";
            };
        }

        String cleanedNumber = phoneNumber.replaceAll("[^\\d+]", "");
        logger.debug("Очищенный номер: {}", cleanedNumber);

        if (!cleanedNumber.matches("^\\+?[78]?[0-9]{10}$")) {
            logger.warn("Неверный формат номера: {}", cleanedNumber);
            return switch (lang) {
                case "en" -> "Invalid phone number format.";
                case "kz" -> "Нөмір пішімі дұрыс емес.";
                default -> "Неверный формат номера.";
            };
        }

        if (cleanedNumber.startsWith("8")) {
            cleanedNumber = "+7" + cleanedNumber.substring(1);
        } else if (cleanedNumber.startsWith("7")) {
            cleanedNumber = "+7" + cleanedNumber.substring(1);
        } else if (!cleanedNumber.startsWith("+")) {
            cleanedNumber = "+" + cleanedNumber;
        }

        logger.info("Форматированный номер для запроса: {}", cleanedNumber);

        RestTemplate restTemplate = new RestTemplate();
        String url = API_URL + "&number=" + cleanedNumber;

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            logger.debug("Ответ от API: {}", response);

            if (response != null && response.containsKey("valid") && (boolean) response.get("valid")) {
                logger.info("Номер {} действителен", cleanedNumber);
                return switch (lang) {
                    case "en" -> "✅Valid number: " + response.get("international_format");
                    case "kz" -> "✅Нөмір жарамды: " + response.get("international_format");
                    default -> "✅Номер действителен: " + response.get("international_format");
                };
            } else {
                logger.warn("Номер {} недействителен", cleanedNumber);
                return switch (lang) {
                    case "en" -> "⚠️Invalid or fraudulent number.";
                    case "kz" -> "⚠️Нөмір жарамсыз немесе алаяқтық.";
                    default -> "⚠️Номер недействителен или мошеннический.";
                };
            }
        } catch (Exception e) {
            logger.error("Ошибка при обращении к API для номера {}: {}", cleanedNumber, e.getMessage());
            return switch (lang) {
                case "en" -> "Error while checking number. Try again later.";
                case "kz" -> "Нөмірді тексеру кезінде қате. Кейінірек көріңіз.";
                default -> "Ошибка при проверке номера. Попробуйте позже.";
            };
        }
    }



}