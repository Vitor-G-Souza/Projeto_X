/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JButton;
import javax.swing.JLabel;

/**
 *
 * @author Discentes
 */
public class Controlador {
    JButton jButton1;
    JButton jButton2;
    JButton jButton3;
    JButton jButton4;
    JButton jButton5;
    
    JLabel jLabel1, jLabel2, jLabel3, jLabel4;

    public Controlador(JButton jButton1, JButton jButton2, JButton jButton3, JButton jButton4, JButton jButton5, JLabel jLabel1, JLabel jLabel2, JLabel jLabel3, JLabel jLabel4) {
        this.jButton1 = jButton1;
        this.jButton2 = jButton2;
        this.jButton3 = jButton3;
        this.jButton4 = jButton4;
        this.jButton5 = jButton5;
        this.jLabel1 = jLabel1;
        this.jLabel2 = jLabel2;
        this.jLabel3 = jLabel3;
        this.jLabel4 = jLabel4;
    }
    
    public void actionFeminicidio(){
        jLabel1.setText("<html> <div style = 'width:350px;'>"+
                "A violência contra mulheres é um problema estrutural que exige enfrentamento constante.");
        jLabel2.setText("<html> <div style = 'width:350px;'>"+
                " O feminicídio representa a forma mais extrema de violência de gênero.");
        jLabel3.setText("<html> <div style = 'width:350px;'>"+
                "A educação e a denúncia são caminhos essenciais para prevenir novos casos.");
        jLabel4.setText("<html> <div style = 'width:350px;'>"+
                " Proteger mulheres é responsabilidade de toda a sociedade.");
    }
    public void actionConquistas(){
        jLabel1.setText("<html> <div style = 'width:350px;'>"+
                " As mulheres transformaram a história ao conquistar direitos que antes eram negados, como o voto e o acesso à educação.");
        jLabel2.setText("<html> <div style = 'width:350px;'>"+
                " Cada avanço feminino abriu portas para que novas gerações pudessem sonhar mais alto.");
        jLabel3.setText("<html> <div style = 'width:350px;'>"+
                "Reconhecer essas conquistas é essencial para entender o quanto a sociedade evoluiu graças à força feminina.");
        jLabel4.setText("<html> <div style = 'width:350px;'>"+
                " Celebrar essas vitórias é também lembrar que a luta continua e que cada passo importa.");
    }
    public void actionTrabalho(){
        jLabel1.setText("<html> <div style = 'width:350px;'>"+
                "Mesmo enfrentando desigualdades, as mulheres ocupam cada vez mais espaços de liderança e inovação.");
        jLabel2.setText("<html> <div style = 'width:350px;'>"+
                " A presença feminina no trabalho impulsiona criatividade, diversidade e resultados mais justos.");
        jLabel3.setText("<html> <div style = 'width:350px;'>"+
                "Valorizar o trabalho das mulheres é reconhecer o impacto real que elas têm na economia e na sociedade.");
        jLabel4.setText("<html> <div style = 'width:350px;'>"+
                "Empoderar mulheres profissionalmente é investir em um futuro mais equilibrado e inclusivo.");
    }
    public void actionSaude(){
        jLabel1.setText("<html> <div style = 'width:350px;'>"+
                " A saúde das mulheres merece atenção, pois muitas acumulam múltiplas tarefas diariamente.");
        jLabel2.setText("<html> <div style = 'width:350px;'>"+
                "Praticar autocuidado não é egoísmo, é uma forma de fortalecer corpo e mente para enfrentar desafios.");
        jLabel3.setText("<html> <div style = 'width:350px;'>"+
                "Falar sobre emoções e buscar apoio é um ato de coragem e maturidade.");
        jLabel4.setText("<html> <div style = 'width:350px;'>"+
                "Uma mulher que cuida de si mesma se torna ainda mais poderosa para transformar o mundo ao seu redor.");
    }
    public void actionEducacao(){
        jLabel1.setText("<html> <div style = 'width:350px;'>"+
                "A educação é uma das ferramentas mais poderosas para ampliar as oportunidades das mulheres no mundo.");
        jLabel2.setText("<html> <div style = 'width:350px;'>"+
                "Quando meninas têm acesso ao estudo, elas transformam não só suas vidas, mas também suas comunidades.");
        jLabel3.setText("<html> <div style = 'width:350px;'>"+
                "Investir na educação feminina é investir em inovação, igualdade e desenvolvimento social.");
        jLabel4.setText("<html> <div style = 'width:350px;'>"+
                "Mulheres educadas tornam-se protagonistas de suas próprias histórias e inspiram outras a seguirem o mesmo caminho.");
    }
}
