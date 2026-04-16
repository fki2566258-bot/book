package chapter25;

import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class ProductAction extends Action {
	public String execute(
		    HttpServletRequest request, HttpServletResponse response
		) throws Exception {

		    String keyword = request.getParameter("keyword");
		    if (keyword == null) keyword = "";

		    // 最小価格の取得（未入力なら0）
		    String minStr = request.getParameter("minPrice");
		    int minPrice = (minStr == null || minStr.isEmpty()) ? 0 : Integer.parseInt(minStr);

		    // 最大価格の取得（未入力なら非常に大きな値）
		    String maxStr = request.getParameter("maxPrice");
		    int maxPrice = (maxStr == null || maxStr.isEmpty()) ? 9999999 : Integer.parseInt(maxStr);

		    ProductDAO dao = new ProductDAO();
		    // 3つの条件で検索
		    List<Product> list = dao.search(keyword, minPrice, maxPrice);

		    request.setAttribute("list", list);
		    return "product.jsp";
		}
}
