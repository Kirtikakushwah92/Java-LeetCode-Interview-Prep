class First_Unique_Character_in_a_String_387{
	public static void main(String[] args){
		String s = "leetcode";
		int result =  findFirstUniqueChar(s);
		System.out.println(result);
	}
	public static int findFirstUniqueChar(String s){
		char[] a = s.toCharArray();
		int[] freq = new int[26];
			// count frequency of each character
			for(int i=0;i<a.length;i++){
				freq[a[i] - 'a']++;
			}
			// find first non-repeating character
			for(int i=0;i<a.length;i++){
				if(freq[a[i]-'a'] ==1){
					return i;
				}	
			}
		
	return -1;
	}
}