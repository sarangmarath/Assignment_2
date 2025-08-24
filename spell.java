import java.util.*;

class spell {
    static String[] splitWords(String s){
        ArrayList<String> w = new ArrayList<>();
        for(int i=0;i<s.length();){
            if(s.charAt(i)==' ' || s.charAt(i)==',' || s.charAt(i)=='.'){ i++; continue; }
            int j = i;
            while(j<s.length() && s.charAt(j)!=' ' && s.charAt(j)!=',' && s.charAt(j)!='.') j++;
            w.add(s.substring(i,j));
            i = j;
        }
        return w.toArray(new String[0]);
    }

    static int distance(String a, String b){
        int d = Math.abs(a.length()-b.length());
        for(int i=0;i<Math.min(a.length(),b.length());i++){
            if(a.charAt(i)!=b.charAt(i)) d++;
        }
        return d;
    }

    static String suggest(String w, String[] dict){
        String best = w;
        int min = 100;
        for(String d : dict){
            int dis = distance(w,d);
            if(dis < min && dis <= 2){ min = dis; best = d; }
        }
        return best;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: "); 
        String s = sc.nextLine();
        
        String[] dict = {"hello","world","java","code","test","spell"};
        String[] ws = splitWords(s);
        
        System.out.println("word | suggestion | distance | status");
        for(String w : ws){
            String sug = suggest(w, dict);
            int d = distance(w,sug);
            String status = (d==0) ? "Correct" : "Misspelled";
            System.out.println(w + " | " + sug + " | " + d + " | " + status);
        }
    }
}
