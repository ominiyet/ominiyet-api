package com.ominiyet.system.util;

public class EmailTemplateUtil {

    private static final String HTML_TEMPLATE = "<!DOCTYPE html>\n" +
            "<html>\n" +
            "<head>\n" +
            "    <meta charset=\"utf-8\">\n" +
            "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
            "    <title>{{SUBJECT}}</title>\n" +
            "    <style>\n" +
            "        body, p, h1, h2, h3, h4, h5, h6 {\n" +
            "            margin: 0;\n" +
            "            padding: 0;\n" +
            "        }\n" +
            "        body {\n" +
            "            font-family: 'Segoe UI', Roboto, 'Helvetica Neue', Helvetica, Arial, sans-serif;\n" +
            "            background-color: #f8fafc;\n" +
            "            color: #1e293b;\n" +
            "            line-height: 1.6;\n" +
            "        }\n" +
            "        .email-wrapper {\n" +
            "            width: 100%;\n" +
            "            background-color: #f8fafc;\n" +
            "            padding: 24px 0;\n" +
            "        }\n" +
            "        .email-container {\n" +
            "            max-width: 600px;\n" +
            "            margin: 0 auto;\n" +
            "            background-color: #ffffff;\n" +
            "            border-radius: 16px;\n" +
            "            overflow: hidden;\n" +
            "            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.06);\n" +
            "        }\n" +
            "        .email-header {\n" +
            "            background: linear-gradient(135deg, #0284c7, #0369a1);\n" +
            "            padding: 28px 24px;\n" +
            "            text-align: center;\n" +
            "        }\n" +
            "        .email-header h1 {\n" +
            "            color: #ffffff;\n" +
            "            font-size: 26px;\n" +
            "            font-weight: 800;\n" +
            "            margin: 0;\n" +
            "            letter-spacing: 0.5px;\n" +
            "        }\n" +
            "        .email-body {\n" +
            "            padding: 36px 28px;\n" +
            "            font-size: 16px;\n" +
            "            color: #334155;\n" +
            "        }\n" +
            "        .email-body p {\n" +
            "            margin-bottom: 16px;\n" +
            "        }\n" +
            "        .email-footer {\n" +
            "            background-color: #f1f5f9;\n" +
            "            padding: 24px;\n" +
            "            text-align: center;\n" +
            "            font-size: 13px;\n" +
            "            color: #64748b;\n" +
            "            border-top: 1px solid #e2e8f0;\n" +
            "        }\n" +
            "        .email-footer p {\n" +
            "            margin-bottom: 8px;\n" +
            "        }\n" +
            "        .email-footer a {\n" +
            "            color: #0284c7;\n" +
            "            text-decoration: none;\n" +
            "            font-weight: 500;\n" +
            "        }\n" +
            "    </style>\n" +
            "</head>\n" +
            "<body>\n" +
            "    <table class=\"email-wrapper\" width=\"100%\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\">\n" +
            "        <tr>\n" +
            "            <td align=\"center\">\n" +
            "                <table class=\"email-container\" width=\"100%\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\">\n" +
            "                    <tr>\n" +
            "                        <td class=\"email-header\">\n" +
            "                            <h1>Ominiyet Villa</h1>\n" +
            "                        </td>\n" +
            "                    </tr>\n" +
            "                    <tr>\n" +
            "                        <td class=\"email-body\">\n" +
            "                            {{CONTENT}}\n" +
            "                        </td>\n" +
            "                    </tr>\n" +
            "                    <tr>\n" +
            "                        <td class=\"email-footer\">\n" +
            "                            <p><strong>Ominiyet Villa Team</strong></p>\n" +
            "                            <p><a href=\"https://ominiyet.com\">ominiyet.com</a></p>\n" +
            "                            <p>This is a system-generated message. Please do not reply directly to this email.</p>\n" +
            "                        </td>\n" +
            "                    </tr>\n" +
            "                </table>\n" +
            "            </td>\n" +
            "        </tr>\n" +
            "    </table>\n" +
            "</body>\n" +
            "</html>";

    public static String getTemplate() {
        return HTML_TEMPLATE;
    }
}
