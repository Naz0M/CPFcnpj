package javaapplication6;

import javax.swing.JOptionPane;

public class JavaApplication6 {

    public static void main(String[] args) {
        while (true) {
            String menu = JOptionPane.showInputDialog("Selecione uma opção:\n1 - Verificar CPF\n2 - Verificar CNPJ\n3 - Sair");
            
            if (menu == null) {
                System.exit(0);
            }
            
            int escolha = Integer.parseInt(menu);

            switch (escolha) {
                case 1: {
                    String r = JOptionPane.showInputDialog("Digite algo: ");
                    int[] cpf = new int[11];
                    int[] rest = new int[11];
                    int x = 10;
                    int total = 0;
                    int dv1 = 0;
                    int dv2 = 0;
                    String ex = "";
                    int soma = 0;

                    for (int i = 0; i < 9; i++) {
                        cpf[i] = Character.getNumericValue(r.charAt(i));
                        rest[i] = (cpf[i] * x);
                        x--;
                    }
                    for (int i = 0; i < 9; i++) {
                        ex = ex + (cpf[i]);
                        soma = soma + rest[i];
                    }
                    total = soma % 11;

                    if (total < 2) {
                        dv1 = 0;
                    } else {
                        dv1 = 11 - total;
                    }

                    cpf[9] = dv1;

                    x = 11;
                    for (int i = 0; i < 10; i++) {
                        rest[i] = (cpf[i] * x);
                        x--;
                    }

                    soma = 0;
                    for (int i = 0; i < 10; i++) {
                        soma = soma + rest[i];
                    }
                    total = soma % 11;

                    if (total < 2) {
                        dv2 = 0;
                    } else {
                        dv2 = 11 - total;
                    }

                    cpf[10] = dv2;
                    ex = ex + dv1 + dv2;

                    String cpfFormatado = ex.substring(0, 3) + "." + 
                                         ex.substring(3, 6) + "." + 
                                         ex.substring(6, 9) + "-" + 
                                         ex.substring(9, 11);

                    JOptionPane.showMessageDialog(null, "CPF completo: " + cpfFormatado);
                    break;
                }

                case 2: {
                    String r = JOptionPane.showInputDialog("Digite algo: ");
                    int[] cnpj = new int[14];
                    int[] rest = new int[14];
                    int x = 5;
                    int total = 0;
                    int dv1 = 0;
                    int dv2 = 0;
                    String ex = "";
                    int soma = 0;

                    for (int i = 0; i < 12; i++) {
                        cnpj[i] = Character.getNumericValue(r.charAt(i));
                        rest[i] = (cnpj[i] * x);
                        x--;
                        if (x < 2) {
                            x = 9;
                        }
                    }
                    for (int i = 0; i < 12; i++) {
                        ex = ex + (cnpj[i]);
                        soma = soma + rest[i];
                    }
                    total = soma % 11;

                    if (total < 2) {
                        dv1 = 0;
                    } else {
                        dv1 = 11 - total;
                    }

                    cnpj[12] = dv1;

                    x = 6;
                    for (int i = 0; i < 13; i++) {
                        rest[i] = (cnpj[i] * x);
                        x--;
                        if (x < 2) {
                            x = 9;
                        }
                    }

                    soma = 0;
                    for (int i = 0; i < 13; i++) {
                        soma = soma + rest[i];
                    }
                    total = soma % 11;

                    if (total < 2) {
                        dv2 = 0;
                    } else {
                        dv2 = 11 - total;
                    }

                    cnpj[13] = dv2;
                    ex = ex + dv1 + dv2;

                    String cnpjFormatado = ex.substring(0, 2) + "." + 
                                          ex.substring(2, 5) + "." + 
                                          ex.substring(5, 8) + "/" + 
                                          ex.substring(8, 12) + "-" + 
                                          ex.substring(12, 14);

                    JOptionPane.showMessageDialog(null, "CNPJ completo: " + cnpjFormatado);
                    break;
                }

                case 3:
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        }
    }
}
