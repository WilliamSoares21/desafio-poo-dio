package com.dio;

import java.time.LocalDate;
import java.util.Scanner;

import com.dio.dominio.Bootcamp;
import com.dio.dominio.Conteudo;
import com.dio.dominio.Curso;
import com.dio.dominio.Dev;
import com.dio.dominio.Mentoria;

public class App {
  private static Scanner scanner = new Scanner(System.in);
  private static Bootcamp bootcamp = new Bootcamp();
  private static Dev devAtual = null;

  public static void main(String[] args) {
    inicializarBootcamp();
    exibirMenuPrincipal();
    scanner.close();
  }

  private static void inicializarBootcamp() {
    bootcamp.setNome("Bootcamp Java Developer");
    bootcamp.setDescricao("Bootcamp completo de Java com foco em POO");

    Curso curso1 = new Curso();
    curso1.setTitulo("Curso de Java Basico");
    curso1.setDescricao("Introducao a linguagem Java");
    curso1.setCargaHoraria(8);

    Curso curso2 = new Curso();
    curso2.setTitulo("Curso de POO em Java");
    curso2.setDescricao("Programacao Orientada a Objetos com Java");
    curso2.setCargaHoraria(12);

    Curso curso3 = new Curso();
    curso3.setTitulo("Curso de Collections");
    curso3.setDescricao("Estruturas de dados em Java");
    curso3.setCargaHoraria(10);

    Mentoria mentoria1 = new Mentoria();
    mentoria1.setTitulo("Mentoria de Java");
    mentoria1.setDescricao("Tirando duvidas sobre Java");
    mentoria1.setData(LocalDate.now());

    Mentoria mentoria2 = new Mentoria();
    mentoria2.setTitulo("Mentoria de POO");
    mentoria2.setDescricao("Boas praticas de POO");
    mentoria2.setData(LocalDate.now().plusDays(7));

    bootcamp.getConteudos().add(curso1);
    bootcamp.getConteudos().add(curso2);
    bootcamp.getConteudos().add(curso3);
    bootcamp.getConteudos().add(mentoria1);
    bootcamp.getConteudos().add(mentoria2);
  }

  private static void exibirMenuPrincipal() {
    int opcao = 0;

    do {
      System.out.println("\n========================================");
      System.out.println("   SISTEMA DE GERENCIAMENTO - BOOTCAMP");
      System.out.println("========================================");
      System.out.println("[1] Cadastrar Dev");
      System.out.println("[2] Listar Bootcamp");
      System.out.println("[3] Inscrever Dev no Bootcamp");
      System.out.println("[4] Progredir nos Estudos");
      System.out.println("[5] Exibir Status do Dev");
      System.out.println("[0] Sair");
      System.out.println("========================================");
      System.out.print("Escolha uma opcao: ");

      try {
        opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
          case 1:
            cadastrarDev();
            break;
          case 2:
            listarBootcamp();
            break;
          case 3:
            inscreverDevNoBootcamp();
            break;
          case 4:
            progredirEstudos();
            break;
          case 5:
            exibirStatusDev();
            break;
          case 0:
            System.out.println("\nEncerrando sistema...");
            break;
          default:
            System.out.println("\nOpcao invalida! Tente novamente.");
        }
      } catch (NumberFormatException e) {
        System.out.println("\nEntrada invalida! Digite um numero.");
        opcao = -1;
      }
    } while (opcao != 0);
  }

  private static void cadastrarDev() {
    System.out.println("\n--- CADASTRO DE DEV ---");
    System.out.print("Digite o nome do Dev: ");
    String nome = scanner.nextLine();

    devAtual = new Dev();
    devAtual.setNome(nome);

    System.out.println("Dev " + nome + " cadastrado com sucesso!");
  }

  private static void listarBootcamp() {
    System.out.println("\n========================================");
    System.out.println("   INFORMACOES DO BOOTCAMP");
    System.out.println("========================================");
    System.out.println("Nome: " + bootcamp.getNome());
    System.out.println("Descricao: " + bootcamp.getDescricao());
    System.out.println("Data Inicial: " + bootcamp.getDataInicial());
    System.out.println("Data Final: " + bootcamp.getDataFinal());
    System.out.println("\nConteudos Disponiveis:");
    System.out.println("----------------------------------------");

    int contador = 1;
    for (var conteudo : bootcamp.getConteudos()) {
      System.out.println("[" + contador++ + "] " + conteudo.getTitulo());
      System.out.println("    " + conteudo.getDescricao());
      System.out.println("    XP: " + conteudo.calcularXp());
      System.out.println();
    }

    System.out.println("Total de Devs Inscritos: " + bootcamp.getDevsInscritos().size());
    System.out.println("========================================");
  }

  private static void inscreverDevNoBootcamp() {
    if (devAtual == null) {
      System.out.println("\nErro: Nenhum Dev cadastrado! Cadastre um Dev primeiro.");
      return;
    }

    devAtual.inscreverBootcamp(bootcamp);
    System.out.println("\nDev " + devAtual.getNome() + " inscrito no bootcamp com sucesso!");
    System.out.println("Total de conteudos disponiveis: " + devAtual.getConteudosInscritos().size());
  }

  private static void progredirEstudos() {
    if (devAtual == null) {
      System.out.println("\nErro: Nenhum Dev cadastrado!");
      return;
    }

    if (devAtual.getConteudosInscritos().isEmpty()) {
      System.out.println("\nVoce nao esta inscrito em nenhum conteudo!");
      return;
    }

    System.out.println("\n--- PROGREDIR NOS ESTUDOS ---");
    var conteudo = devAtual.getConteudosInscritos().stream().findFirst().get();
    System.out.println("Concluindo: " + conteudo.getTitulo());

    devAtual.progredir();

    System.out.println("Parabens! Voce ganhou " + conteudo.calcularXp() + " XP!");
    System.out.println("XP Total: " + devAtual.calcularTotalXp());
  }

  private static void exibirStatusDev() {
    if (devAtual == null) {
      System.out.println("\nErro: Nenhum Dev cadastrado!");
      return;
    }

    System.out.println("\n========================================");
    System.out.println("   STATUS DO DESENVOLVEDOR");
    System.out.println("========================================");
    System.out.println("Nome: " + devAtual.getNome());
    System.out.println("XP Total: " + devAtual.calcularTotalXp());
    System.out.println("\nConteudos Concluidos: " + devAtual.getConteudosConcluidos().size());

    if (!devAtual.getConteudosConcluidos().isEmpty()) {
      System.out.println("----------------------------------------");
      for (var conteudo : devAtual.getConteudosConcluidos()) {
        System.out.println("- " + conteudo.getTitulo() + " (XP: " + conteudo.calcularXp() + ")");
      }
    }

    System.out.println("\nConteudos Pendentes: " + devAtual.getConteudosInscritos().size());

    if (!devAtual.getConteudosInscritos().isEmpty()) {
      System.out.println("----------------------------------------");
      for (var conteudo : devAtual.getConteudosInscritos()) {
        System.out.println("- " + conteudo.getTitulo());
      }
    }

    System.out.println("========================================");
  }
}
