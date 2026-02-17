import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Arquivo_Java {
    private String nomearquivo;
    private RandomAccessFile arquivo;
    private int comparacao,movimento;

    public int getComparacao() {
        return comparacao;
    }

    public void initComparacao() {
        this.comparacao = 0;
    }

    public int getMovimento() {
        return movimento;
    }

    public void initMovimento() {
        this.movimento = 0;
    }

    public Arquivo_Java(String nomearquivo) {
        try {
            arquivo = new RandomAccessFile(nomearquivo, "rw");
        } catch (IOException e) {
        }
    }

    public RandomAccessFile getArquivo() {
        return arquivo;
    }

    public void truncate(long pos) //desloca eof
    {
        try {
            arquivo.setLength(pos * Registro.length());
        } catch (IOException exc) {
        }
    }

    //semelhante ao feof() da linguagem C
    //verifica se o ponteiro esta no <EOF> do arquivo
    public boolean eof() {
        boolean retorno = false;
        try {
            if (arquivo.getFilePointer() == arquivo.length())
                retorno = true;
        } catch (IOException e) {
        }
        return (retorno);
    }

    //insere um Registro no final do arquivo, passado por par�metro
    public void inserirRegNoFinal(Registro reg) {
        //seekArq(filesize());//ultimo byte
        reg.gravaNoArq(arquivo);
    }

    public void exibirArq() {
        int i;
        Registro aux = new Registro();
        seekArq(0);
        i = 0;
        while (!this.eof()) {
            aux.leDoArq(arquivo);
            aux.exibirReg();
            i++;
        }
    }


    public void seekArq(int pos) {
        try {
            arquivo.seek(pos * Registro.length());
        } catch (IOException e) {
        }
    }

    public void leArq() {
        int numero;

        for (int i=8; i>0; i--) {

            numero = i;
            inserirRegNoFinal(new Registro(numero));
        }

    }

    public void ordenado()
    {
        int numero;
        String lixo;

        for (int i=0; i<1024; i++) {
            numero = i;
            inserirRegNoFinal(new Registro(numero));
        }
    }

    public void reverso()
    {
        int numero;

        for (int i=1024; i>0; i--) {
            numero = i;
            inserirRegNoFinal(new Registro(numero));
        }
    }

    public void randomico()
    {
        int numero,aux;
        Random ran = new Random();
        for (int i=0; i<1024; i++) {
            aux = ran.nextInt(1024);
            numero = aux;
            inserirRegNoFinal(new Registro(numero));
        }
    }



    public int filesize() {
        try
        {
            return (int)arquivo.length()/Registro.length();
        }
        catch (IOException e)
        {
            return 0;
        }
    }


//ORDENAÇÕES

    public void insercaoDireta() {
        int TL = filesize(), j;
        Registro regi = new Registro();
        Registro regAux = new Registro();

        for (int i = 1; i < TL; i++) {
            seekArq(i-1);
            regi.leDoArq(arquivo);
            regAux.leDoArq(arquivo);
            j = i;
            comparacao++;
            
            while (j > 0 && regAux.getNumero() < regi.getNumero()) { //regAux.getCodigo() no novo.
                seekArq(j);
                regi.gravaNoArq(arquivo);
                j--;
                seekArq(j-1);
                regi.leDoArq(arquivo);
                movimento++;
                comparacao++;
            }
            seekArq(j);
            regAux.gravaNoArq(arquivo);
            movimento++;
        }
    }

    public void insercaoBinaria() {
        int TL = filesize(), pos;
        Registro regi = new Registro();
        Registro regaux = new Registro();
        Registro regaux2 = new Registro();

        for (int i = 1; i < TL; i++) {
            seekArq(i);
            regi.leDoArq(arquivo);
            pos = buscaBinaria(regi.getNumero(), i);
            for (int j = i; j > pos; j--) {
                seekArq(j-1);
                regaux.leDoArq(arquivo);
                regaux2.leDoArq(arquivo);
                seekArq(j-1);
                regaux2.gravaNoArq(arquivo);
                regaux.gravaNoArq(arquivo);
                movimento+=2;
            }
            seekArq(pos);
            regi.gravaNoArq(arquivo);
        }
    }

    public int buscaBinaria (int cod, int TL) {
        Registro regmeio = new Registro();
        int ini, fim, meio;
        ini = 0;
        fim = TL-1;
        meio = (ini + fim) / 2;
        seekArq(meio);
        regmeio.leDoArq(arquivo);
        comparacao++;
        while(ini <= fim && cod != regmeio.getNumero()) {
            if(cod > regmeio.getNumero())
                ini = meio + 1;
            else
                fim = meio - 1;
            meio = (ini + fim) / 2;
            seekArq(meio);
            regmeio.leDoArq(arquivo);
            comparacao+=2;
        }

        if(ini > fim)
            return ini;
        return meio;
    }
    public void selecaoDireta() {
        int menor, posmenor, TL;
        Registro regi, regj;

        regi = new Registro();
        regj = new Registro();
        TL = filesize();

        for(int i = 0; i < TL - 1; i++) {
            posmenor = i;
            seekArq(i);
            regi.leDoArq(arquivo);
            menor = regi.getNumero();

            for (int j = i + 1; j < TL; j++) {
                regj.leDoArq(arquivo);
                comparacao++;
                if(regj.getNumero() < menor) {
                    posmenor = j;
                    menor = regj.getNumero();
                }
            }

            seekArq(i);
            regi.leDoArq(arquivo);
            seekArq(posmenor);
            regj.leDoArq(arquivo);

            seekArq(i);
            regj.gravaNoArq(arquivo);
            seekArq(posmenor);
            regi.gravaNoArq(arquivo);
            movimento+=2;
        }

    }

    public void bolha()
    {
        int tl = filesize();
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        while(tl>1)
        {
            for(int i=0;i<tl-1;i++)
            {
                seekArq(i);
                reg1.leDoArq(arquivo);
                reg2.leDoArq(arquivo);
                comparacao++;
                if(reg1.getNumero() > reg2.getNumero())
                {
                    seekArq(i);
                    reg2.gravaNoArq(arquivo);
                    reg1.gravaNoArq(arquivo);
                    movimento+=2;
                }
            }
            tl--;
        }
    }

    public void shake()
    {
        int ini =0,fim = filesize()-1;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();
        while (ini<fim)
        {
            for(int i=ini;i<fim;i++)
            {
                seekArq(i);
                reg1.leDoArq(arquivo);
                reg2.leDoArq(arquivo);
                comparacao++;
                if(reg1.getNumero()>reg2.getNumero())
                {
                    seekArq(i);
                    reg2.gravaNoArq(arquivo);
                    reg1.gravaNoArq(arquivo);
                    movimento+=2;
                }
            }
            fim--;
            for(int i = fim;i>ini;i--)
            {
                seekArq(i);
                reg1.leDoArq(arquivo);
                seekArq(i-1);
                reg2.leDoArq(arquivo);
                comparacao++;
                if(reg1.getNumero()<reg2.getNumero())
                {
                    seekArq(i-1);
                    reg1.gravaNoArq(arquivo);
                    reg2.gravaNoArq(arquivo);
                    movimento+=2;
                }
            }
            ini++;
        }
    }

    public void heap()
    {
        int tl2 = filesize();
        int pai,fe,fd,maior;
        Registro regFe = new Registro();
        Registro regFd = new Registro();
        Registro regPai = new Registro();
        Registro aux = new Registro();
        while(tl2>1)
        {
            pai = tl2/2-1;
            while(pai>=0)
            {
                seekArq(pai);
                regPai.leDoArq(arquivo);
                fe = pai *2 +1;
                seekArq(fe);
                regFe.leDoArq(arquivo);
                fd = fe+1;
                if(fd<tl2)
                {
                    seekArq(fd);
                    regFd.leDoArq(arquivo);
                    comparacao++;
                    if(regFd.getNumero() > regFe.getNumero())
                        maior = fd;
                    else
                        maior = fe;
                }
                else
                    maior = fe;
                seekArq(maior);
                aux.leDoArq(arquivo);
                comparacao++;
                if(aux.getNumero() > regPai.getNumero())
                {
                    seekArq(maior);
                    regPai.gravaNoArq(arquivo);
                    seekArq(pai);
                    aux.gravaNoArq(arquivo);
                    movimento+=2;
                }
                pai--;
            }
            seekArq(0);
            aux.leDoArq(arquivo);
            seekArq(tl2-1);
            regPai.leDoArq(arquivo);
            seekArq(0);
            regPai.gravaNoArq(arquivo);
            seekArq(tl2-1);
            aux.gravaNoArq(arquivo);
            movimento+=2;
            tl2--;
        }

    }

  public void quickCp(int ini,int fim)
  {
      int i=ini, j=fim,pivo;
      pivo = (i+j)/2;
      Registro regi = new Registro();
      Registro regj = new Registro();
      Registro regp = new Registro();
      while(i<j)
      {
          seekArq(i);
          regi.leDoArq(arquivo);
          seekArq(pivo);
          regp.leDoArq(arquivo);
          seekArq(j);
          regj.leDoArq(arquivo);
          comparacao++;
          while(regi.getNumero()< regp.getNumero())
          {
              i++;
              seekArq(i);
              regi.leDoArq(arquivo);
              comparacao++;
          }
          comparacao++;
          while(regj.getNumero()> regp.getNumero())
          {
              j--;
              seekArq(j);
              regj.leDoArq(arquivo);
              comparacao++;
          }

          if(i<=j)
          {
              seekArq(i);
              regj.gravaNoArq(arquivo);
              seekArq(j);
              regi.gravaNoArq(arquivo);
              movimento+=2;
              i++;
              j--;
          }
      }
      if(ini<j)
          quickCp(ini,j);
      if(i<fim)
          quickCp(i,fim);
  }

  public void shell()
  {
      int i,j,k,dist =4,tl = filesize();
      Registro reg1,reg2;
      reg1 = new Registro();
      reg2 = new Registro();
      while(dist>0)
      {
              for(i=0;i<dist;i++)
              {
                  for(j=i;j+dist<tl;j+=dist)
                  {
                      seekArq(j);
                      reg1.leDoArq(arquivo);
                      seekArq(j+dist);
                      reg2.leDoArq(arquivo);
                      comparacao++;
                      if(reg1.getNumero()>reg2.getNumero())
                      {
                          seekArq(j);
                          reg2.gravaNoArq(arquivo);
                          seekArq(j+dist);
                          reg1.gravaNoArq(arquivo);
                          movimento+=2;
                          k = j;
                          seekArq(k);
                          reg1.leDoArq(arquivo);
                          if(k-dist>=i)
                          {
                              seekArq(k-dist);
                              reg2.leDoArq(arquivo);
                          }
                          comparacao++;
                          while(k-dist>=i && reg2.getNumero()> reg1.getNumero())
                          {
                              seekArq(k-dist);
                              reg1.gravaNoArq(arquivo);
                              seekArq(k);
                              reg2.gravaNoArq(arquivo);
                              movimento+=2;
                              if(k-dist>=i)
                              {
                                  k-=dist;
                                  seekArq(k);
                                  reg1.leDoArq(arquivo);
                                  if (k-dist>=i)
                                  {
                                      seekArq(k-dist);
                                      reg2.leDoArq(arquivo);
                                  }

                              }
                              comparacao++;
                          }
                      }
                  }
              }
              dist = dist/2;
      }
  }

  public void quickSp(int ini,int fim)
  {
      int i=ini,j=fim;
      Registro regi = new Registro();
      Registro regj = new Registro();
      while(i<j)
      {
          seekArq(i);
          regi.leDoArq(arquivo);
          seekArq(j);
          regj.leDoArq(arquivo);
          comparacao++;
          while(i<j && regi.getNumero()<= regj.getNumero())
          {
              i++;
              seekArq(i);
              regi.leDoArq(arquivo);
              comparacao++;
          }
          seekArq(i);
          regj.gravaNoArq(arquivo);
          seekArq(j);
          regi.gravaNoArq(arquivo);
          movimento+=2;
          comparacao++;
          while(regj.getNumero()>= regi.getNumero())
          {
              j--;
              seekArq(j);
              regj.leDoArq(arquivo);
              comparacao++;
          }
      }
      if(i-1>ini)
          quickSp(ini,i-1);
      if(j+1<fim)
          quickSp(j+1,fim);
  }


    public void merge1() throws FileNotFoundException {
        int i, j, k, TL = filesize();
        int seq = 1, aux,var;
        Registro reg = new Registro();
        Registro regaux = new Registro();
        k=0;

        RandomAccessFile arq = new RandomAccessFile("temp.dat", "rw");

        while (seq < TL) {
            aux =var= seq;

            // separar vetores
            for (i=0; i<TL; i++) {
                seekArq(i);
                reg.leDoArq(arquivo);
                try{
                    arq.seek(i * Registro.length());
                    reg.gravaNoArq(arq);
                }catch(Exception e){}
                movimento++;
            }

            i=j=k=0;
            while (k < TL) {

                while (i < aux && j < aux) {
                    try{
                        arq.seek(i * Registro.length());
                        reg.leDoArq(arq);
                    }catch(Exception e){}
                    try{
                        arq.seek((j+(TL/2)) * Registro.length());
                        regaux.leDoArq(arq);
                    }catch(Exception e){}
                    comparacao++;
                    if (reg.getNumero() < regaux.getNumero()) {
                        seekArq(k++);
                        reg.gravaNoArq(arquivo);
                        i++;
                    }
                    else {
                        seekArq(k++);
                        regaux.gravaNoArq(arquivo);
                        j++;
                    }
                    movimento++;
                }

                while (i < aux) {
                    try{
                        arq.seek(i * Registro.length());
                        reg.leDoArq(arq);
                        seekArq(k++);
                        reg.gravaNoArq(arquivo);
                    }catch(Exception e){}
                    i++;
                    movimento++;
                }

                while (j < aux) {
                    try{
                        arq.seek((j+(TL/2)) * Registro.length());
                        regaux.leDoArq(arq);
                        seekArq(k++);
                        regaux.gravaNoArq(arquivo);
                    }catch(Exception e){}
                    j++;
                    movimento++;
                }
                aux +=var;
            }
            seq *= 2;
        }
    }

    public void merge2C() {
        try {
            Registro reg = new Registro();
            RandomAccessFile temp = new RandomAccessFile("auxmerge2.dat", "rw");
            merge2(0, filesize()-1, temp);
        }catch (Exception e){

        }


    }

    public void merge2 (int esq, int dir, RandomAccessFile temp) {
        if (esq < dir) {
            int meio = (esq+dir)/2;
            merge2(esq, meio, temp);
            merge2(meio+1, dir, temp);
            fusao(esq, meio+1, meio, dir, temp);
        }
    }


    public void fusao(int ini1, int ini2, int fim1, int fim2, RandomAccessFile temp) {
        try {
            Registro reg = new Registro();
            Registro regaux = new Registro();
            int i = ini1, j = ini2, k = ini1;

            while (i <= fim1 && j <= fim2) {
                seekArq(i);
                reg.leDoArq(arquivo);
                seekArq(j);
                regaux.leDoArq(arquivo);
                comparacao++;
                if (reg.getNumero() < regaux.getNumero()) {
                    temp.seek((long) k * Registro.length());
                    reg.gravaNoArq(temp);
                    i++;
                }
                else {
                    temp.seek((long) k * Registro.length());
                    regaux.gravaNoArq(temp);
                    j++;
                }
                k++;
                movimento++;
            }

            while (i <= fim1) {
                seekArq(i++);
                reg.leDoArq(arquivo);
                temp.seek((long) k * Registro.length());
                reg.gravaNoArq(temp);
                k++;
                movimento++;
            }
            while (j <= fim2) {
                seekArq(j++);
                regaux.leDoArq(arquivo);
                temp.seek((long) k * Registro.length());
                regaux.gravaNoArq(temp);
                k++;
                movimento++;
            }

            k = ini1;

            while (k <= fim2) {
                temp.seek((long) k * Registro.length());
                reg.leDoArq(temp);
                seekArq(k);
                reg.gravaNoArq(arquivo);
                k++;
                movimento++;
            }
        }catch(Exception e){}
    }


    public int maior()
    {
        Registro reg = new Registro();
        int m =0;
        seekArq(0);
        reg.leDoArq(arquivo);
        while (!eof())
        {
            if(reg.getNumero()>m)
                m = reg.getNumero();
            reg.leDoArq(arquivo);
        }
        if(reg.getNumero()>m)
            m = reg.getNumero();
        return m;
    }

    public Registro busca(int i)
    {
        Registro reg = new Registro();
        Registro aux = new Registro(-1);
        for(int j=0;j<filesize();j++)
        {
            seekArq(j);
            reg.leDoArq(arquivo);
            comparacao++;
            if (reg!= null && reg.getNumero() == i)
            {
                seekArq(j);
                aux.gravaNoArq(arquivo);
                movimento++;
                return reg;
            }
        }
        return null;
    }

    public void counting()
    {
        int max = maior();
        int baldes[] = new int[max+1];
        Registro breg[] = new Registro[filesize()];
        Registro reg1 = new Registro();
        for(int i=0;i< baldes.length;i++)
            baldes[i] = 0;

        seekArq(0);
        reg1.leDoArq(arquivo);
        while (!eof())
        {
            baldes[reg1.getNumero()]++;
            reg1.leDoArq(arquivo);
        }
        baldes[reg1.getNumero()]++;

        for (int i=0, k=0;i< baldes.length;i++)
            for (int j=baldes[i];j>0;j--)
            {
                reg1 = busca(i);
                if (reg1 != null)
                {
                    breg[k] = reg1;
                    k++;
                    movimento++;
                }
            }
        seekArq(0);
        for(int i=0;i< breg.length;i++)
        {
            reg1 = breg[i];
            reg1.gravaNoArq(arquivo);
            movimento++;
        }
    }



    public void bucket () {
        int i=0;
        int maior=0;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();
        ArrayList<ArrayList<Integer>> buckets = new ArrayList<>();

        for (i = 0; i < filesize(); i++) {
            seekArq(i); reg1.leDoArq(arquivo);
            comparacao++;
            if (reg1.getNumero() > maior)
                maior = reg1.getNumero();
        }

        for (i=0; i < filesize(); i++) {
            buckets.add(new ArrayList<>());
        }

        for (i=0; i < filesize(); i++) {
            seekArq(i); reg1.leDoArq(arquivo);
            int valor =reg1.getNumero();
            int posBucket = (int) ((valor * filesize()) / (maior + 1));
            buckets.get(posBucket).add(reg1.getNumero());
        }

        ArrayList<Integer> sort = new ArrayList<Integer>();
        for (i = 0; i < buckets.size(); i++) {
            ArrayList<Integer> sorted = buckets.get(i);
            Collections.sort(sorted);
            sort.addAll(sorted);
        }

        for (i=0; i < sort.size(); i++) {
            int cod = posi(sort.get(i));

            seekArq(cod);
            reg2.leDoArq(arquivo);
            seekArq(i);
            reg1.leDoArq(arquivo);

            seekArq(cod);
            reg1.gravaNoArq(arquivo);
            seekArq(i);
            reg2.gravaNoArq(arquivo);
            movimento+=2;
        }
    }
    public int posi(int cod) {
        int pos;
        Registro reg = new Registro();
        seekArq(0);
        reg.leDoArq(arquivo);
        pos = 0;
        comparacao++;
        for (int i=1; i < filesize() && reg.getNumero() != cod; i++) {
            seekArq(i);
            reg.leDoArq(arquivo);
            pos++;
            comparacao++;
        }
        return pos;
    }

    public void radix () {
        try {
            RandomAccessFile temp = new RandomAccessFile("auxRadix.dat", "rw");
            temp.setLength(0);
            Registro reg = new Registro();
            int maiorValor = 0;
            for (int i=0; i < filesize(); i++) {
                seekArq(i);
                reg.leDoArq(arquivo);
                comparacao++;
                if(reg.getNumero()>maiorValor)
                    maiorValor = reg.getNumero();
            }


            for (int digito = 1; maiorValor / digito > 0; digito *= 10) {
                countRadix(digito, temp);
            }


        }catch(Exception e){}
    }

    public void countRadix (int exp, RandomAccessFile temp) {
        try {
            int TL = filesize(), maiorValor=0;
            Registro reg = new Registro();
            int[] contagem = new int[10];

            for (int i = 0; i < TL; i++) {
                seekArq(i);
                reg.leDoArq(arquivo);
                contagem[(reg.getNumero()/exp)%10]++;
            }

            for (int i = 1; i < contagem.length; i++) {
                contagem[i] += contagem[i-1];
            }

            for (int i = TL - 1; i >= 0; i--) {
                seekArq(i);
                reg.leDoArq(arquivo);
                temp.seek((long) (contagem[(reg.getNumero() / exp) % 10] - 1) * Registro.length());
                reg.gravaNoArq(temp);
                contagem[(reg.getNumero() / exp) % 10]--;
                movimento++;
            }

            for(int i = 0; i < filesize(); i++) {
                temp.seek((long) i * Registro.length());
                reg.leDoArq(temp);
                seekArq(i);
                reg.gravaNoArq(arquivo);
                movimento++;
            }

        }catch (Exception e){}
    }

    public void comb () {
        int tl = filesize();
        double fatorReducao = 1.3;
        Registro regi = new Registro();
        Registro regj = new Registro();
        boolean trocas = true;

        while (tl > 1 || trocas) {
            tl = (int) (tl / fatorReducao);

            if (tl < 1) {
                tl = 1;
            }

            trocas = false;

            for (int i = 0; i + tl < filesize(); i++) {
                seekArq(i);
                regi.leDoArq(arquivo);

                seekArq(i + tl);
                regj.leDoArq(arquivo);
                comparacao++;
                if (regi.getNumero() > regj.getNumero()) {
                    seekArq(i);
                    regj.gravaNoArq(arquivo);
                    seekArq(i + tl);
                    regi.gravaNoArq(arquivo);
                    movimento+=2;
                    trocas = true;
                }
            }
        }
    }

    public void gnome() {
        int pos = 0;
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        while (pos < filesize()) {
            seekArq(pos);
            reg1.leDoArq(arquivo);
            reg2.leDoArq(arquivo);

            comparacao++;
            if (reg1.getNumero() <= reg2.getNumero())
                pos++;
            else {
                seekArq(pos);
                reg2.gravaNoArq(arquivo);
                reg1.gravaNoArq(arquivo);
                movimento+=2;
                if (pos > 0) {
                    pos--;
                }
            }
        }
    }

    public void tim()
    {
        try{
            RandomAccessFile tim = new RandomAccessFile("Tim.dat", "rw");
            tim.setLength(0);
            int minRun = 32, aux;

            for (int i = 0; i < filesize(); i += minRun) {
                int fi = i + minRun;
                if (fi < filesize()) {
                    inserTim(i, fi);
                } else  {
                    inserTim(i, filesize());
                }
            }

            aux = minRun;
            while (aux < filesize()) {
                seekArq(0);
                int ini = 0;
                while (ini < filesize()) {
                    if (ini + (2 * aux) < filesize()) {
                        fusao(ini, (ini + (ini + 2 * aux) - 1), (ini + (ini + (2 * aux) - 1)) / 2, (ini + (2 * aux) - 1), tim);
                    }
                    else {
                        fusao(ini, (ini + (filesize()-1)/2) + 1, (ini + (filesize()-1)/2), filesize()-1, tim);
                    }
                    ini += 2*aux;
                }
                aux *= 2;
            }


        }catch(Exception e){}
    }


    public void inserTim(int ini, int fi) {
        Registro reg1 = new Registro();
        Registro reg2 = new Registro();

        for (int i = ini; i < fi; i++) {
            seekArq(i-1);
            reg1.leDoArq(arquivo);
            reg2.leDoArq(arquivo);
            int j = i;
            comparacao++;
            while (j > 0 && reg2.getNumero() < reg1.getNumero()) {
                seekArq(j);
                reg1.gravaNoArq(arquivo);
                j--;
                seekArq(j-1);
                reg1.leDoArq(arquivo);
                movimento++;
                comparacao++;
            }
            seekArq(j);
            reg2.gravaNoArq(arquivo);
            movimento++;
        }
    }


    public void copiaArquivo(RandomAccessFile arquivo) {
        try{
            Registro reg1 = new Registro();
            int tam = (int) (arquivo.length()/Registro.length());
            arquivo.seek(0);
            for(int i=0;i<tam;i++)
            {
                reg1.leDoArq(arquivo);
                seekArq(i);
                reg1.gravaNoArq(this.getArquivo());
            }
        } catch (Exception e) {

        }
    }

}