class Isomorphic_Strings_205{
	public static void main(String[]args){
		String s = "add";
		String t = "egg";
		boolean result = isomorphicString(s,t);
		System.out.println(result);
	}
	public static boolean isomorphicString(String s,String t){
		int[] mpSt = new int[256];
		int[] mpTt = new int[256];
		for(int i=0;i<256;i++){
			mpSt[i]= -1;
			mpTt[i]= -1 ;
		}
		for(int i=0;i<s.length();i++){
			char ch1 = s.charAt(i);
			char ch2 = t.charAt(i);
			if(mpSt[ch1]==-1 && mpTt[ch2] == -1){
				mpSt[ch1]=ch2;
				mpTt[ch2]=ch1;
			}
			else if(mpSt[ch1] != -1 && mpTt[ch2] == -1){
				return false;
			}
		}
		return true;
			
	}
}

