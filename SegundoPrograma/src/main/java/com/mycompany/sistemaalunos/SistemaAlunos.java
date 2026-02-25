package com.mycompany.sistemaalunos;
import java.util.Scanner;
import java.util.ArrayList;

public class SistemaAlunos {
    ArrayList<Aluno> turma = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantidade_alunos;
        System.out.print("Quantos alunos estão matriculados na turma? ");
        quantidade_alunos = sc.nextByte();
        sc.nextLine();
        SistemaAlunos programa = new SistemaAlunos();
        
        for(int i = 0; i < quantidade_alunos; i++){
            programa.registrar_aluno(sc);
        }
        
        for(Aluno aluno : programa.turma){
            System.out.printf("\nAluno:%s\nMedia:%.2f\n",aluno.name,aluno.media);
            if(aluno.approved){
                System.out.print("Status:Aprovado\n");
                continue;
            }
            System.out.print("Status:Reprovado\n");
        }
    };
    
    public void registrar_aluno(Scanner sc){
        boolean approved = false;
        System.out.print("\nQual o nome do aluno? ");
        String name = sc.nextLine();
        System.out.print("Qual foi sua primeira nota? ");
        float n1 = sc.nextFloat();
        sc.nextLine();
        System.out.print("Qual foi sua segunda nota? ");
        float n2 = sc.nextFloat();
        sc.nextLine();
        float media = (n1+n2)/2;
        
        if(media > 7){
            approved = true;
        }     
        this.turma.add(new Aluno(name,media,approved));
    }
    
    public static float calcular_nota(float n1, float n2){     
        return (n1+n2)/2;
    }
}

class Aluno{
    String name;
    float media;
    boolean approved;
    public Aluno(String name, float media, boolean approved){
        this.name = name;
        this.media = media;
        this.approved = approved;
    };
}
