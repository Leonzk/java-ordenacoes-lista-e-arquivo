package ListaDinamica;

import static java.lang.System.out;

public class Lista {
    private No inicio;
    private No fim;

    public Lista() {
        inicio = null;
        fim = null;
    }

    public No getInicio() {
        return inicio;
    }

    public void setInicio(No inicio) {
        if(getInicio() == null)
            fim = this.inicio = inicio;
        else{
            this.inicio.setAnt(inicio);
            inicio.setProx(this.inicio);
            this.inicio = inicio;
        }
    }

    public No getFim() {
        return fim;
    }

    public void setFim(No fim) {
        if(getFim() == null)
            setInicio(fim);
        else{
            this.fim.setProx(fim);
            fim.setAnt(this.fim);
            this.fim = fim;
        }
    }

    private int sizeLista(No ini, No fim){
        int i = 0;
        No aux = ini;
        while(aux != fim.getProx()){
            aux = aux.getProx();
            i++;
        }

        return i;
    }

    public void inserirNoFim(int valor){
        setFim(new No(valor, null, null));
    }

    public void exibe(){
        No aux = inicio;
        while(aux != null){
            out.println(aux.getInfo());
            aux = aux.getProx();
        }
    }

    public No buscaExaustiva(int valor){
        No aux = inicio;
        while(aux != null && aux.getInfo() != valor)
            aux = aux.getProx();

        return aux;
    }

    public void remover(int valor){
        No aux = buscaExaustiva(valor);
        if(aux != null){
            if (inicio == fim)
                inicio = fim = null;
            else
                if(inicio == aux){
                    inicio = inicio.getProx();
                    inicio.setAnt(null);
                }else if(fim == aux){
                    fim = fim.getAnt();
                    fim.setProx(null);
                }else{
                    aux.getAnt().setProx(aux.getProx());
                    aux.getProx().setAnt(aux.getAnt());
                }

        }
    }

    // ============================= METODOS DE ORDENAÇÃO =============================

    public void insercaoDireta(){
        No i = inicio.getProx(), j;
        while(i != null){
            j = i;
            int aux = i.getInfo();
            while(j != inicio && aux < j.getAnt().getInfo()){
                j.setInfo(j.getAnt().getInfo());
                j = j.getProx();
            }
            j.setInfo(aux);
            i = i.getProx();
        }
    }

    private No buscaPos(No inicio, int TL){
        No aux = inicio;
        for(int i = 0;aux != null && i < TL; i++)
            aux = aux.getProx();

        return aux;
    }

    private No buscaBinaria(int valor, No fim){
        No i = inicio, f = fim, meio = buscaPos(inicio, sizeLista(inicio, fim)/2);
        while(i != null && f != null && i != f && meio.getInfo() != valor){
            if(valor > meio.getInfo())
                i =  meio.getProx();
            else
                f = meio.getAnt();
            meio = buscaPos(i, sizeLista(i, f)/2);
        }
        if(valor > meio.getInfo())
            return meio.getProx();
        return meio;
    }

    public void insercaoBinaria(){
        int valor;
        No aux;
        for(No i = inicio.getProx(); i != null; i = i.getProx()){
            valor = i.getInfo();
            aux = buscaBinaria(valor, i);
            for(No j = i; j != aux; j = j.getAnt())
                j.setInfo(valor);

        }
    }

    public void selecaoDireta(){
        No i = inicio, j;
        while(i != null){
            j = i.getProx();
            No min = i;
            while(j != null){
                if(min.getInfo() > j.getInfo())
                    min = j;

                j = j.getProx();
            }
            int aux = i.getInfo();
            i.setInfo(min.getInfo());
            min.setInfo(aux);
            i =  i.getProx();
        }
    }

    public void bubbleSort(){
        No i =  inicio, j;
        boolean flag = true;
        try {
            while (flag) {
                flag = false;
                j = fim;
                while (j != i) {
                    if (i.getInfo() > j.getInfo()) {
                        int aux = i.getInfo();
                        i.setInfo(j.getInfo());
                        j.setInfo(aux);
                        flag = true;
                    }
                    j = j.getAnt();
                }
                i = i.getProx();
            }
        }catch (Exception e){
            out.print(e.getMessage());
        }
    }

    public void shakeSort(){
        No ini = inicio, fim = this.fim;
        boolean flag = true;
        while (ini != fim && flag){
            flag = false;
            for(No i = ini; i != fim; i = i.getProx())
                if (i.getInfo() > i.getProx().getInfo()) {
                    int aux = i.getInfo();
                    i.setInfo(i.getProx().getInfo());
                    i.getProx().setInfo(aux);
                    flag = true;
                }

            fim = fim.getAnt();
            if(flag){
                flag = false;
                for(No i = fim; i != ini; i = i.getAnt())
                    if (i.getInfo() < i.getAnt().getInfo()) {
                        int aux = i.getInfo();
                        i.setInfo(i.getAnt().getInfo());
                        i.getAnt().setInfo(aux);
                        flag = true;
                    }
            }
            ini = ini.getProx();
        }
    }
    private int calculaDist(){
        No aux = inicio;
        int dist = 1, TL = sizeLista(inicio, fim);
        while(dist < TL){
            aux = aux.getProx();
            dist = dist * 3 + 1;
        }
        return dist / 3;
    }

    public void shellSort(){
        int dist = calculaDist();
        while(dist > 0){
            for(No i = buscaPos(inicio, dist); i != null; i = i.getProx()){
                int aux = i.getInfo(), pos = sizeLista(inicio, i);
                while(pos >= dist && aux < buscaPos(inicio, pos - dist).getInfo()){
                    buscaPos(inicio, pos).setInfo(buscaPos(inicio, pos - dist).getInfo()); // vet[pos] = vet[pos-dist]
                    pos = pos - dist;
                }
                buscaPos(inicio, pos).setInfo(aux);
            }
            dist = dist / 3;
        }
    }

    public void heapSort(){
        int fe, fd, maiorF, aux;
        No pai;
        No TL = fim;
        while(TL != inicio.getProx()){
            for(pai = buscaPos(inicio, sizeLista(inicio, TL)/2 - 1); pai != null; pai = pai.getAnt()){
                fe = sizeLista(inicio, pai) * 2 + 1;
                fd = fe + 1;
                maiorF = fe;
                if(fd < sizeLista(inicio, TL) && buscaPos(inicio, fd).getInfo() > buscaPos(inicio, fe).getInfo())
                    maiorF = fd;

                if(buscaPos(inicio, maiorF).getInfo() > pai.getInfo()){
                    aux = pai.getInfo();
                    pai.setInfo(buscaPos(inicio, maiorF).getInfo());
                    buscaPos(inicio, maiorF).setInfo(aux);
                }
            }
            aux = inicio.getInfo();
            inicio.setInfo(TL.getInfo());
            TL.setInfo(aux);
            TL = TL.getAnt();
        }
    }

    public void quickSortSemPivo(No primeiro, No ultimo){
        No ini = primeiro, fim = ultimo;
        int aux;
        while(sizeLista(primeiro, ini) <  sizeLista(primeiro, fim)){
            while(sizeLista(primeiro, ini) <  sizeLista(primeiro, fim) && ini.getInfo() <= fim.getInfo())
                ini = ini.getProx();

            aux = ini.getInfo();
            ini.setInfo(fim.getInfo());
            fim.setInfo(aux);

            while(sizeLista(primeiro, ini) <  sizeLista(primeiro, fim) && fim.getInfo() >= ini.getInfo())
                fim = fim.getAnt();

            aux = ini.getInfo();
            ini.setInfo(fim.getInfo());
            fim.setInfo(aux);
        }
        if(sizeLista(primeiro, primeiro) <  sizeLista(primeiro, ini.getAnt()))
            quickSortSemPivo(primeiro, ini.getAnt());
        if(sizeLista(primeiro, fim.getProx()) <  sizeLista(primeiro, ultimo))
            quickSortSemPivo(fim.getProx(), ultimo);
    }

    public void quickSortComPivo(No primeiro, No ultimo){
        No ini = primeiro, fim = ultimo, pivo = buscaPos(primeiro, sizeLista(primeiro, ultimo)/2);
        int aux;
        while(sizeLista(primeiro, ini) <  sizeLista(primeiro, fim)){
            while(ini.getInfo() < pivo.getInfo())
                ini = ini.getProx();
            while(fim.getInfo() > pivo.getInfo())
                fim = fim.getAnt();

            if(sizeLista(primeiro, ini) <=  sizeLista(primeiro, fim)){
                aux = ini.getInfo();
                ini.setInfo(fim.getInfo());
                fim.setInfo(aux);
                ini = ini.getProx();
                fim = fim.getAnt();
            }
        }
        if(sizeLista(primeiro, primeiro) <  sizeLista(primeiro, fim))
            quickSortComPivo(primeiro, fim);
        if(sizeLista(primeiro, ini) <  sizeLista(primeiro, ultimo))
            quickSortComPivo(ini, ultimo);
    }


    public void mergeSortPrimeiro(){
        int seq = 1, TL = sizeLista(inicio, fim);
        Lista lista1 = new Lista(), lista2 = new Lista();

        while(seq < TL){
            particao(lista1,lista2);
            fusao(lista1,lista2,seq);
            seq *= 2;
        }
    }

    private void particao(Lista l1,Lista l2){
        int TL = sizeLista(inicio, fim);
        No noLista = inicio;
        int i = 0;
        for(; i < TL/2; i++, noLista = noLista.getProx())
            l1.inserirNoFim(noLista.getInfo());

        for(;i < TL; i++, noLista = noLista.getProx())
            l2.inserirNoFim(noLista.getInfo());

    }

    private void fusao(Lista li, Lista lj, int seq){
        No i = li.getInicio(), j = lj.getInicio(), k = inicio;
        int TL = sizeLista(inicio, fim), aux_seq = seq;
        while(sizeLista(inicio, k) < TL){
            while(sizeLista(li.getInicio(), i) < seq && sizeLista(lj.getInicio(), j) < seq)
                if(i.getInfo() < j.getInfo()){
                    k.setInfo(i.getInfo());
                    i = i.getProx();
                }else{
                    k.setInfo(j.getInfo());
                    j = j.getAnt();
                }
            while(sizeLista(li.getInicio(), i) < seq){
                k.setInfo(i.getInfo());
                i = i.getProx();
            }
            while(sizeLista(lj.getInicio(), j) < seq){
                k.setInfo(j.getInfo());
                j = j.getAnt();
            }
            seq += aux_seq;
        }
    }

    public void mergeSortSegundo(){
        Lista aux = new Lista();
        mergeDois(0, sizeLista(inicio, fim), aux);
    }

    private void mergeDois(int esq, int dir, Lista l2){
        if(esq < dir){
            int meio = (esq + dir) / 2;
            mergeDois(esq, meio, l2);
            mergeDois(meio+1, dir, l2);
            fusaoDois(esq, meio, meio + 1, dir, l2);
        }
    }

    private void fusaoDois(int ini1, int fim1, int ini2, int fim2, Lista lista) {
        int i=ini1,j=ini2,k=0;
        No noi = buscaPos(inicio,ini1), noj = buscaPos(inicio,ini2), nok;

        while (i <= fim1 && j <= fim2){
            if(noi.getInfo() < noj.getInfo()){
                lista.inserirNoFim(noi.getInfo());
                noi = noi.getProx();
                i++;
            }
            else{
                lista.inserirNoFim(noj.getInfo());
                noj = noj.getProx();
                j++;
            }
            k++;
        }
        while (i<=fim1){
            lista.inserirNoFim(noi.getInfo());
            noi = noi.getProx();
            i++;
            k++;
        }
        while (j<=fim2){
            lista.inserirNoFim(noj.getInfo());
            noj = noj.getProx();
            j++;
            k++;
        }

        noi = buscaPos(inicio, ini1);
        nok = lista.getInicio();

        for (i = 0; i < k; i++){
            noi.setInfo(nok.getInfo());
            noi = noi.getProx();
            nok = nok.getProx();
        }

    }


}
