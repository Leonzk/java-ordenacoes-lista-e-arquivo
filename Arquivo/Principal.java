import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Principal {
    Arquivo_Java arqOrd = new Arquivo_Java("ordenado.dat");
    Arquivo_Java arqRev = new Arquivo_Java("reverso.dat");
    Arquivo_Java arqRand = new Arquivo_Java("randomico.dat");
    Arquivo_Java arqTabela = new Arquivo_Java("tabela.txt");
    Arquivo_Java auxRev = new Arquivo_Java("auxRev.dat"),auxRand = new Arquivo_Java("auxRand.dat");
    public void geraTabela() throws IOException {
        arqTabela.getArquivo().writeBytes("Metodos de Ordenacao ||     Arquivo Ordenado              ||    Arquivo em Ordem Reversa       ||        Arquivo Randomico         \n");
        arqTabela.getArquivo().writeBytes("                     ||Com P.\t|Comp E.\t|Mov P\t.|Mov E.\t|Tempo \t||Com P.\t|Comp E.\t|Mov P.\t|Mov E.\t|Tempo \t||Com P.\t|Comp E.\t|Mov P.\t|Mov E.\t|Tempo\n");
        arqOrd.ordenado();
        arqRev.reverso();
        arqRand.randomico();
        Long tini,tfim,ttotalO,ttotalRev,ttotalRand;
        int compO,movO,compRev,movRev,compRand,movRand,minCom,medComp,maxComp,minMov,medMov,maxMov;
        //INSERCAO DIRETA//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.insercaoDireta();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = compO-1;
        minMov = 3*(movO-1);
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.initMovimento();
        tini = System.currentTimeMillis();
        auxRev.insercaoDireta();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = ((compRev*compRev+compRev-4)/4);
        maxMov = ((movRev*movRev+ 3*movRev-4)/2);
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.insercaoDireta();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = ((compRand*compRand+compRand-2)/4);
        medMov = ((movRand*movRand+(9*movRand)-10)/4);


        arqTabela.getArquivo().writeBytes("Insertion Sort    ||    "+compO+"||  "+minCom+"||    "+movO+"  ||   "+minMov+"  ||  "+ttotalO/1000+"  ||  "+compRev+"  ||  "+maxComp+"  ||  "+movRev+" || "+maxMov+" || "+ttotalRev/1000+"  ||  "+compRand+"  || "+medComp+"  || "+movRand+"  || "+medMov+" || "+ttotalRand/1000+"||\n");

        //INSERÇÃO BINÁRIA//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.insercaoBinaria();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = 0;
        minMov = 3*(movO-1);
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.initMovimento();
        tini = System.currentTimeMillis();
        auxRev.insercaoBinaria();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = 0;
        maxMov = ((movRev*movRev+ 3*movRev-4)/2);
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.insercaoBinaria();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = 0;
        medMov = ((movRand*movRand+9*movRand-10)/4);


        arqTabela.getArquivo().writeBytes("Insercao Binaria\t||  "+compO+"  || "+minCom+"  || "+movO+"  || "+minMov+"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+maxComp+"  || "+movRev+"  || "+maxMov+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+medComp+"  || "+movRand+"  || "+medMov+"  || "+ttotalRand/1000+"||\n");

        //SELEÇÃO//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.selecaoDireta();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = (compO*compO-compO)/2;
        minMov = 3*(movO-1);
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.insercaoDireta();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = (compRev*compRev-compRev)/2;
        maxMov = (movRev*movRev+ 3*(movRev-1));
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.selecaoDireta();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = (compRand*compRand-compRand)/2;
        medMov = 0;

        arqTabela.getArquivo().writeBytes("Select Sort\t||   "+compO+"  || "+minCom+"  || "+movO+" || "+minMov+"  || "+ttotalO/1000+"  ||  "+compRev+"  ||  "+maxComp+"  ||  "+movRev+"  ||  "+maxMov+"  ||  "+ttotalRev/1000+"  ||  "+compRand+"  || "+medComp+"  || "+movRand+"  || "+medMov+"  || "+ttotalRand/1000+"||\n");

        //BOLHA//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.bolha();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = (compO*compO-compO)/2;
        minMov = 0;
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.bolha();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = (compRev*compRev-compRev)/2;
        maxMov = 3*(movRev*movRev-movRev)/4;
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.bolha();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = (compRand*compRand-compRand)/2;
        medMov = 3*(movRand*movRand-movRand)/2;

        arqTabela.getArquivo().writeBytes("Bubble Sort\t|| "+compO+" || "  +minCom+"  || "+movO+"  || "+minMov+"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+maxComp+"  || "+movRev+"  || "+maxMov+"  || "+ttotalRev/1000+"  ||  "+compRand+" || "+medComp+" || "+movRand+" || "+medMov+"  || "+ttotalRand/1000+"  ||\n");

        //SHAKE//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.shake();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = (compO*compO-compO)/2;
        minMov = 0;
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.shake();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = (compRev*compRev-compRev)/2;
        maxMov = 3*(movRev*movRev-movRev)/4;
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.shake();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = (compRand*compRand-compRand)/2;
        medMov = 3*(movRand*movRand-movRand)/2;

        arqTabela.getArquivo().writeBytes("Shake Sort\t||  "+compO+"  || "+minCom+"   || "+movO+"  ||  "+minMov+"  ||  "+ttotalO/1000+"  ||  "+compRev+"  ||  "+maxComp+"  || "+movRev+" || "+maxMov+" || "+ttotalRev/1000+"  ||  "+compRand+"  || "+medComp+"  || "+movRand+"  || "+medMov+"  || "+ttotalRand/1000+"||\n");

        //SHELL//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.shell();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;
        minCom = compO-1;
        minMov = 3*(movO-1);
        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.shell();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();
        maxComp = ((compRev*compRev+compRev-4)/4);
        maxMov = ((movRev*movRev+ 3*movRev-4)/2);
        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.shell();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();
        medComp = ((compRand*compRand+compRand-2)/4);
        medMov = ((movRand*movRand+(9*movRand)-10)/4);

        arqTabela.getArquivo().writeBytes("Shell\t||  "+compO+"  || "+"-"+"  || "+movO+" || "+ "-" +"  || "+ttotalO/1000+"||"+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  ||  "+"-"+"  || "+movRand+"  ||  "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //HEAP//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.heap();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.heap();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.heap();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Heap\t||  "+compO+"  || "+"-"+"  || "+movO+"  || "+ "-" +"  || "+ttotalO/1000+" ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+" || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //QUICK SEM PIVO//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.quickSp(0,arqOrd.filesize()-1);
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.quickSp(0,auxRev.filesize()-1);
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.quickSp(0,auxRand.filesize()-1);
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Quick s/pivo\t||  "+compO+"  || "+"-"+"  || "+movO+"  || "+ "-" +"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  || "+compRand+"  || "+"-"+"  || "+movRand+" || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //Quick com Pivo
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.quickCp(0,arqOrd.filesize()-1);
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.quickCp(0,auxRev.filesize()-1);
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.quickCp(0, auxRand.filesize()-1);
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Quick c/pivo\t|| "+compO+" || "+"-"+"  || "+movO+" || "+ "-" +" || "+ttotalO/1000+" ||  "+compRev+" ||  "+"-"+" || "+movRev+" || "+"-"+" || "+ttotalRev/1000+"  ||  "+compRand+" || "+"-"+"  || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+" ||\n");

        //Merge 1 //
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.merge1();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.merge1();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.merge1();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Merge 1\t||  "+compO+"  || "+"-"+"  || "+movO+"  || "+ "-" +"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+" || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //Merge 2//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.merge2C();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.merge2C();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.merge2C();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Merge 2\t||  "+compO+" || "+"-"+"  || "+movO+"  || "+ "-" +"  || "+ttotalO/1000+"  ||"+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //Counting//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.counting();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.counting();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.counting();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Counting\t||  "+compO+"  || "+"-"+"  || "+movO+"  || "+ "-" +"  ||  "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //Bucket//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.bucket();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.bucket();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.bucket();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Bucket\t|| "+compO+"  || "+"-"+" || "+movO+"  || "+ "-" +"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+"  ||  "+ttotalRand/1000+"  ||\n");

        //Radix//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.radix();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.radix();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.radix();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Radix\t||  "+compO+"  || "+"-"+" || "+movO+"  ||  "+ "-" +"  ||  "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+" || "+ttotalRand/1000+" ||\n");

        //Comb//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.comb();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.comb();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.comb();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Comb\t|| "+compO+" || "+"-"+" || "+movO+" || "+ "-" +"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  || "+ttotalRev/1000+" || "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");

        //Gnome//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.gnome();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.gnome();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.gnome();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();

        arqTabela.getArquivo().writeBytes("Gnome\t||  "+compO+"  || "+"-"+"  ||   "+movO+"  || "+ "-" +"  ||  "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+"  || "+"-"+"  ||  "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+" || "+ttotalRand/1000+"  ||\n");

        //Tim//
        //-------ORDENADO---------//
        arqOrd.initMovimento();
        arqOrd.initComparacao();
        tini = System.currentTimeMillis();
        arqOrd.tim();
        tfim = System.currentTimeMillis();
        compO = arqOrd.getComparacao();
        movO = arqOrd.getMovimento();
        ttotalO = tfim-tini;

        //-------REVERSO---------//
        auxRev.copiaArquivo(arqRev.getArquivo());
        auxRev.initComparacao();
        auxRev.selecaoDireta();
        tini = System.currentTimeMillis();
        auxRev.tim();
        tfim = System.currentTimeMillis();
        ttotalRev = tfim-tini;
        compRev = auxRev.getComparacao();
        movRev = auxRev.getMovimento();

        //------RANDOMICO--------//
        auxRand.copiaArquivo(arqRand.getArquivo());
        auxRand.initMovimento();
        auxRand.initComparacao();
        tini = System.currentTimeMillis();
        auxRand.tim();
        tfim = System.currentTimeMillis();
        ttotalRand = tfim-tini;
        compRand = auxRand.getComparacao();
        movRand = auxRand.getMovimento();


        arqTabela.getArquivo().writeBytes("Tim\t|| "+compO+"  || "+"-"+"  ||  "+movO+"  || "+ "-" +"  || "+ttotalO/1000+"  ||  "+compRev+"  || "+"-"+"  || "+movRev+" || "+"-"+"  ||  "+ttotalRev/1000+"  ||  "+compRand+"  || "+"-"+"  || "+movRand+"  || "+"-"+"  || "+ttotalRand/1000+"  ||\n");


    }



}
