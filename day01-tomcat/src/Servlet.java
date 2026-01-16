import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//@WebServlet("/Servlet01")
public class Servlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        /*
        * 1.浏览器请求的报文请求体  HttpServletRequest  响应的报文 1tomcat接收到请求后，
        * 2.会将请求报文的信息转换一个HttpServletRequest对象， 
        *
        * 3.该对象中包含了请求中的所有信息请求行请求头请求体 2tomcat同时创建了一个HttpServletResponse对象，
        * 4.该对象用于承装要响应给 客户端的信息，后面，该对象会被转换成响应的报文响应行
        *
        * tomcat根据请求的url资源路径，找到对应的Servlet类 实际化Servlet 实现Service发方法
        *      需要传入：HttpServletRequest    HttpServletResponse对象
         * */
         int a =10;
        System.out.println(10 / 1);
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("GBK");
        String userName = req.getParameter("userName");
        String password = req.getParameter("password");
        System.out.println("userName= "+ userName +"password= "+password);

        if (userName.equals("admin")){
            resp.getWriter().write("<h1>NO</h1>");
            resp.getWriter().write("<h1>"+"Sorry,"+userName+"</h1>");
        }else{
            resp.getWriter().write("<h1>YES</h1>");
            resp.getWriter().write("<h1>"+"Hello,"+userName+"</h1>");
        }
    }
}
