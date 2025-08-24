import java.util.*;

class pass {
    static int upper(String s){
        int c=0;
        for(int i=0;i<s.length();i++)
            if(s.charAt(i)>='A' && s.charAt(i)<='Z') c++;
        return c;
    }

    static int lower(String s){
        int c=0;
        for(int i=0;i<s.length();i++)
            if(s.charAt(i)>='a' && s.charAt(i)<='z') c++;
        return c;
    }

    static int digit(String s){
        int c=0;
        for(int i=0;i<s.length();i++)
            if(s.charAt(i)>='0' && s.charAt(i)<='9') c++;
        return c;
    }

    static int special(String s){
        int c=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!(ch>='A' && ch<='Z') && !(ch>='a' && ch<='z') && !(ch>='0' && ch<='9')) c++;
        }
        return c;
    }

    static String strength(String s){
        int score = 0;
        score += Math.max(0,s.length()-8)*2;
        if(upper(s)>0) score+=10;
        if(lower(s)>0) score+=10;
        if(digit(s)>0) score+=10;
        if(special(s)>0) score+=10;
        String low = s.toLowerCase();
        if(low.contains("123") || low.contains("abc") || low.contains("qwerty")) score-=10;

        if(score<=20) return "Weak";
        else if(score<=50) return "Medium";
        else return "Strong";
    }

    static String gen(int len){
        String u="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String l="abcdefghijklmnopqrstuvwxyz";
        String d="0123456789";
        String s="@#$%&*";
        String all=u+l+d+s;
        StringBuilder p=new StringBuilder();
        Random r=new Random();
        p.append(u.charAt(r.nextInt(u.length())));
        p.append(l.charAt(r.nextInt(l.length())));
        p.append(d.charAt(r.nextInt(d.length())));
        p.append(s.charAt(r.nextInt(s.length())));
        for(int i=4;i<len;i++) p.append(all.charAt(r.nextInt(all.length())));
        // shuffle
        for(int i=0;i<p.length();i++){
            int j=r.nextInt(p.length());
            char tmp=p.charAt(i);
            p.setCharAt(i,p.charAt(j));
            p.setCharAt(j,tmp);
        }
        return p.toString();
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("how many passwords to check? ");
        int n=sc.nextInt(); sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.print("password: ");
            String pw=sc.nextLine();
            System.out.println("Upper="+upper(pw)+", Lower="+lower(pw)+", Digit="+digit(pw)+", Special="+special(pw)+", Strength="+strength(pw));
        }

        System.out.print("generate strong password of length: ");
        int len=sc.nextInt();
        System.out.println("Strong password: "+gen(len));
    }
}

