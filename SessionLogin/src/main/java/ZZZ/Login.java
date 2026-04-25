package ZZZ;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		SessionInfo si = new SessionInfo();
		
		
		//セッションオブジェクト生成
		HttpSession session = request.getSession();
					
		// 現在日時を取得
        LocalDateTime nowDate = LocalDateTime.now();
        
        // 表示形式を指定
        DateTimeFormatter dtf3 =
        DateTimeFormatter.ofPattern("yyyy/MM/dd_HH:mm:ss");
        String sessiongentime = dtf3.format(nowDate);
            
        String sessionname = request.getParameter("sessionname");
        
        si.setSessionusername(sessionname);
        
        si.setSessiontime(sessiongentime);
        
        //System.out.println(sessionname);
        
        String name1 = si.getSessionusername();
        String time1 =  si.getSessiontime();
        
        System.out.println(name1);
        System.out.println(time1);
        
        //セッションスコープとしてSessionInfoを保管する
        session.setAttribute("si",si);
        
        //String result_name = (String)session.getAttribute("name");
        //String result_time = (String)session.getAttribute("time");
        
        
        //request.setAttribute("result_name", result_name);
		//request.setAttribute("result_time", result_time);
        
		
		
        // sessionresult.jsp にページ遷移
        RequestDispatcher dispatch = request.getRequestDispatcher("sessionresult.jsp");
	    dispatch.forward(request, response);
	
		
		
		
        
		
		
		
		
	}

}
