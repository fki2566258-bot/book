package chapter25;

import java.util.ArrayList;
import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class FavoriteUpdateAction extends Action {
    @SuppressWarnings("unchecked")
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        int id = Integer.parseInt(request.getParameter("id"));

        // セッションから現在のお気に入りリストを取得
        List<Product> favorite = (List<Product>)session.getAttribute("favorite");
        if (favorite == null) {
            favorite = new ArrayList<>();
        }

        // 既にリストにあるかチェック
        Product target = null;
        for (Product p : favorite) {
            if (p.getId() == id) {
                target = p;
                break;
            }
        }

        if (target != null) {
            favorite.remove(target); // あれば削除（❤→♡）
        } else {
            ProductDAO dao = new ProductDAO();
            Product p = dao.searchById(id); // なければ追加（♡→❤）
            if (p != null) favorite.add(p);
        }

        session.setAttribute("favorite", favorite);
        
        // 遷移元がウィッシュリスト画面ならそこへ、それ以外なら商品一覧へ戻る
        String from = request.getParameter("from");
        if ("favorite".equals(from)) {
            return "favorite.jsp";
        }
        return "Product.action"; 
    }
}