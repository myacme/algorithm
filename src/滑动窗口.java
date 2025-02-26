import java.util.HashSet;
import java.util.LinkedHashMap;

/**
 * @author ljx
 * @version 1.0.0
 * @create 2023/9/19 16:02
 */

public class 滑动窗口 {

	/**
	 * 最长不重复子字符串
	 *
	 * @param args
	 */
	public static void main(String[] args) {
		LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
		String str = "abcnbml";
		int left = 0;
		int max = 0;
		String str2 = "";
		for (int right = 0; right < str.length(); right++) {
			while (left <= right) {
				String s = str.substring(left, right + 1);
				if (!"".equals(s)) {
					char[] chars = s.toCharArray();
					HashSet set = new HashSet();
					for (char c : chars) {
						set.add(c);
					}
					if (set.size() < chars.length) {
						left += 1;
						continue;
					}
					if (max < s.length()){
						max = s.length();
						map.clear();
					}
					map.put(s, left);
					break;
				}
				break;
			}
		}
		map.forEach((k, v) -> {
			System.out.println(k + " " + v);
		});
	}
}