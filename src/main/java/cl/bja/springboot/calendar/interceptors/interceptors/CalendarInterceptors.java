package cl.bja.springboot.calendar.interceptors.interceptors;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;


@Component("calendarInterceptors")
public class CalendarInterceptors implements HandlerInterceptor {

    @Value("${config.calendar.open}")
    private Integer open;

    @Value("${config.calendar.close}")
    private Integer close;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        System.out.println("hour = " + hour);
        if (hour >= open && hour < close) {
            StringBuilder message = new StringBuilder("Bienvenidos al sistema de atencion al cliente ");
            message.append(" - ");
            message.append(" atendemos desde las : ");
            message.append(open);
            message.append(" hasta las: ");
            message.append(close);
            message.append(" gracias por su visita!");
            request.setAttribute("message", message.toString());
            return true;
        }

        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object>  data = new HashMap<>();
        StringBuilder message = new StringBuilder("Cerrado! fuera del horario de atencion - ");
        message.append(open);
        message.append(" hasta las: ");
        message.append(close);
        message.append(" gracias por su visita!");
        data.put("message", message.toString());
        data.put("date", calendar.getTime().toString());
        response.setContentType("application/json");
        response.setStatus(401);
        response.getWriter().write(mapper.writeValueAsString(data));
            return false;
    }


    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }
}
