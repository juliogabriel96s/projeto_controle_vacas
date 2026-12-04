//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int opcao = -1;
    int tamVetor = 10;
    int qtdVacas = 0;
    Vaca[] vacas= new Vaca[tamVetor];
    Leite leite = new Leite();

    do{
        imprimirMenu();
        opcao = input.nextInt();
        input.nextLine();

        switch (opcao){
            case 1:
                System.out.println("#### Cadastrar Vaca ####");
                vacas[qtdVacas] = cadastrarVaca();
                qtdVacas++;
                break;
            case 2:
                System.out.println("#### Listar Vacas ####");
                listarVacas(vacas, qtdVacas);
                break;
            case 3:
                System.out.println("#### Exibir uma Vaca ####");
                exibirVaca(vacas, qtdVacas);
                break;
            case 4:
                System.out.println("#### Editas Vaca ####");
                editarVaca(vacas, qtdVacas);
                break;
            case 5:
                System.out.println("#### Excluir Vaca ####");
                int opcaoExcluirVaca = excluirVacas(vacas, qtdVacas);
                if(opcaoExcluirVaca == 1){
                    qtdVacas--;
                }
                break;
            case 6:
                System.out.println("#### Registrar produção de leite ####");
                registrandoQtdLeiteVacaeTotal(vacas, qtdVacas, leite);
                break;
            case 7:
                System.out.println("#### Vendas do Leite ####");
                vendaLeite(leite);
                break;
            case 8:
                System.out.println("#### Saindo ####");
                saindoSistema();
                break;
            default:
                opcaoErrada();

        }

    }while (opcao != 8);
}

void imprimirMenu(){
    System.out.println("#### Menu ####");
    System.out.println("#### 1- Cadastrar Vaca ####");
    System.out.println("#### 2- Listar Vacas #####");
    System.out.println("#### 3- Buscar Vaca ####");
    System.out.println("#### 4- Editar Vaca ####");
    System.out.println("#### 5 -Excluir Vaca ####");
    System.out.println("#### 6- Alterar a quantidade de leite produzido no dia ####");
    System.out.println("#### 7- Leite Vendido ####");
    System.out.println("#### 8- Sair do sistema ####");
}
 Vaca cadastrarVaca(){
    Scanner input = new Scanner(System.in);
    Vaca vaca = new Vaca();
    Leite leite = new Leite();

     System.out.println("Escreva o Id da vaca: ");
     vaca.id = input.nextLine();
     System.out.println("Escreva o Brico da vaca: ");
     vaca.brinco = input.nextLine();
     System.out.println("Escreva o Nome da vaca: ");
     vaca.nome = input.nextLine();
     System.out.println("Escreva o peso da vaca: ");
     vaca.peso = input.nextDouble();
     input.nextLine();
     System.out.println("Escreva a Raça da vaca: ");
     vaca.raca = input.nextLine();

     return  vaca;
 }

 void listarVacas(Vaca[] vaca, int qtdVaca){
    for(int i = 0; i < qtdVaca; i++){
        System.out.println("Id da vaca: " + vaca[i].id);
        System.out.println("Brico da vaca: " + vaca[i].brinco);
        System.out.println("Nome da vaca: " + vaca[i].nome);
        System.out.println("Peso da vaca: " + vaca[i].peso);
        System.out.println("Raça da vaca: " + vaca[i].raca);
        System.out.println("Quantidade de litros de leite produzido: " + vaca[i].qtdLitrosLeite);
        System.out.println();
    }
 }

 int buscarVaca(String id, Vaca[] vaca, int qtdVaca){
    int posicao = -1;

    for(int i = 0; i < qtdVaca; i++){
        if(vaca[i].id.equals(id)){
            posicao = i;
            break;
        }
    }

    return posicao;
 }

 void exibirVaca(Vaca[] vaca, int qtdVaca){
    Scanner input = new Scanner(System.in);
    System.out.println("Digite o id da vaca: ");
    String id = input.nextLine();

    int posicao = buscarVaca(id, vaca, qtdVaca);

    if(posicao != -1){
        System.out.println();
        System.out.println("Id da vaca: " + vaca[posicao].id);
        System.out.println("Brinco da vaca: " + vaca[posicao].brinco);
        System.out.println("Nome da vaca: " + vaca[posicao].nome);
        System.out.println("Peso da vaca: " + vaca[posicao].peso);
        System.out.println("Raça da vaca: " + vaca[posicao].raca);
        System.out.println("Quantidade de litros de leite da da vaca no dia: " + vaca[posicao].qtdLitrosLeite);
        System.out.println();
    }

 }

 void editarVaca(Vaca[] vaca, int qtdVaca){
     Scanner input = new Scanner(System.in);
     System.out.println("Digite o id da vaca: ");
     String id = input.nextLine();

     int posicao = buscarVaca(id, vaca, qtdVaca);

     if(posicao != -1){
         System.out.println();
         System.out.println("Edite o brinco da vaca: ");
         vaca[posicao].brinco = input.nextLine();
         System.out.println("Edite o nome da vaca: ");
         vaca[posicao].nome = input.nextLine();
         System.out.println("Edite o peso da vaca: ");
         vaca[posicao].peso = input.nextDouble();
         input.nextLine();
         System.out.println("Edite a raça da vaca: ");
         vaca[posicao].raca = input.nextLine();
         System.out.println();
     }
 }

 int excluirVacas(Vaca[] vaca, int qtdVaca){
     Scanner input = new Scanner(System.in);
     System.out.println("Digite o id da vaca: ");
     String id = input.nextLine();

     int posicao = buscarVaca(id, vaca, qtdVaca);
     int escolha = 0;

     if(posicao != -1){
         System.out.println("Deseja realmente excluir a vaca " + vaca[posicao].id);
         System.out.println("Nome da vaca: " + vaca[posicao].nome);
         System.out.println("1- Sim");
         System.out.println("2 - Não");
         System.out.println("Escolha");
         escolha = input.nextInt();

         if(escolha == 1){
            vaca[posicao] = vaca[qtdVaca - 1];
         } else if(escolha == 2){
             System.out.println("Opção escolhida de não excluir a vaca");
         } else{
             System.out.println("Opção invalida");
         }
     }

     return escolha;
 }

 void registrandoQtdLeiteVacaeTotal(Vaca[] vaca, int qtdVacas, Leite leite){
    leite.qtdVacas = qtdVacas;
    Scanner input = new Scanner(System.in);
    for(int i = 0; i < qtdVacas; i++){
        System.out.println("Vaca com o id " + vaca[i].id + " com o nome: " + vaca[i].nome);
        System.out.println("Produziu quantos litros de leite hoje: " );
        vaca[i].qtdLitrosLeite = input.nextDouble();
    }
     for(int i = 0; i < qtdVacas; i++){
         leite.totalLitroLeite += vaca[i].qtdLitrosLeite;
     }

     System.out.println("Total geral de leite produzido acumulado: " + leite.totalLitroLeite);
 }

 void vendaLeite(Leite leite){
    Scanner input = new Scanner(System.in);


     System.out.println("Digite a quantidade de litros de leite vendida: ");
     double leiteVendidoRetiradoEstoque = input.nextDouble();

     if(leite.totalLitroLeite > leiteVendidoRetiradoEstoque){
         leite.totalLitroLeiteVendido = leiteVendidoRetiradoEstoque;
         leite.totalLitroLeite -= leite.totalLitroLeiteVendido;
         double variavelPSomaLitroleiteVendido = leite.totalLitroLeiteVendido * 2.5;

         leite.dinheiroVendasLeite += variavelPSomaLitroleiteVendido;

     } else{
         System.out.println("O estoque não possui essa quantidade de leite.");

     }

     System.out.println("Você tem " + leite.totalLitroLeite + " L de leite no estoque.");
     System.out.println("O total de dinheiro recebido com as vendas do leite: " + leite.dinheiroVendasLeite);


 }


 void saindoSistema(){
     System.out.println("Saindo do sistema.");
 }

void opcaoErrada(){
    System.out.println("Opcao invalida, digite de 1 a 8.");
}