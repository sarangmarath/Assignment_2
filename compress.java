import java.util.*;

class compress {
    static char[] chars;   // store character
    static int[] freq;     // store frequency
    static int m;          // number of unique chars

    static void countFreq(String t){
        chars = new char[t.length()];
        freq = new int[t.length()];
        m = 0;
        for(int i=0;i<t.length();i++){
            char c = t.charAt(i);
            int idx = -1;
            for(int j=0;j<m;j++) if(chars[j]==c){ idx=j; break; }
            if(idx!=-1) freq[idx]++;
            else { chars[m]=c; freq[m]=1; m++; }
        }
    }

    static void displayFreq(){
        System.out.println("Char | Freq");
        for(int i=0;i<m;i++) System.out.println(chars[i]+" | "+freq[i]);
    }

    static String compressText(String t){
        StringBuilder comp = new StringBuilder();
        for(int i=0;i<t.length();i++){
            for(int j=0;j<m;j++){
                if(t.charAt(i)==chars[j]) { comp.append(j); break; }
            }
        }
        return comp.toString();
    }

    static String decompressText(String comp){
        StringBuilder dec = new StringBuilder();
        for(int i=0;i<comp.length();i++){
            int idx = comp.charAt(i)-'0';
            dec.append(chars[idx]);
        }
        return dec.toString();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to compress: ");
        String t = sc.nextLine();

        countFreq(t);
        displayFreq();

        String comp = compressText(t);
        System.out.println("Compressed: "+comp);

        String dec = decompressText(comp);
        System.out.println("Decompressed: "+dec);
    }
}

