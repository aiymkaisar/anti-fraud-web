package com.example.practice3.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class SafeBrowsingService {

    private static final Logger logger = LoggerFactory.getLogger(SafeBrowsingService.class);

    private static final String API_KEY = "AIzaSyA3C8WrGJpGRW9HjHFSHSq9ERJKDk4sNbQ";
    private static final String API_URL = "https://safebrowsing.googleapis.com/v4/threatMatches:find?key=" + API_KEY;

    public String checkUrlSafety(String url, String lang) {
        logger.info("Проверка URL: {}", url);

        if (url == null || url.isBlank()) {
            logger.warn("Пустой URL.");
            return switch (lang) {
                case "en" -> "URL is empty.";
                case "kz" -> "Сілтеме бос.";
                default -> "Ссылка пуста.";
            };
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            logger.warn("Неверный формат URL: {}", url);
            return switch (lang) {
                case "en" -> "❌ This is not a valid URL.";
                case "kz" -> "❌ Бұл жарамды сілтеме емес.";
                default -> "❌ Это не ссылка.";
            };
        }

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("client", Map.of("clientId", "cyberbot", "clientVersion", "1.0"));
        requestBody.put("threatInfo", Map.of(
                "threatTypes", new String[]{"MALWARE", "SOCIAL_ENGINEERING", "UNWANTED_SOFTWARE"},
                "platformTypes", new String[]{"ANY_PLATFORM"},
                "threatEntryTypes", new String[]{"URL"},
                "threatEntries", new Object[]{Map.of("url", url)}
        ));

        try {
            logger.debug("Отправка запроса в Google Safe Browsing API: {}", requestBody);

            Map<String, Object> response = restTemplate.postForObject(API_URL, requestBody, Map.class);

            logger.debug("Ответ от Google Safe Browsing API: {}", response);

            if (response != null && response.containsKey("matches")) {
                logger.warn("URL найден в базе угроз: {}", url);
                return switch (lang) {
                    case "en" -> "⚠️ The website may be dangerous.";
                    case "kz" -> "⚠️ Бұл веб-сайт қауіпті болуы мүмкін.";
                    default -> "⚠️ Сайт может быть опасным.";
                };
            } else {
                logger.info("URL безопасен: {}", url);
                return switch (lang) {
                    case "en" -> "✅ The website is safe.";
                    case "kz" -> "✅ Веб-сайт қауіпсіз.";
                    default -> "✅ Сайт безопасен.";
                };
            }

        } catch (Exception e) {
            logger.error("Ошибка при проверке URL: {}", url, e);
            return switch (lang) {
                case "en" -> "Error while checking the link. Try again later.";
                case "kz" -> "Сілтемені тексеру кезінде қате. Кейінірек қайталап көріңіз.";
                default -> "Ошибка при проверке ссылки. Попробуйте позже.";
            };
        }
    }
}