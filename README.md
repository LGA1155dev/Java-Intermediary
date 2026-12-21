# 📚 Aprendendo Java Intermediario e documentando a experiência


## 📈 Progresso

* [x] Dia 1 concluído
* [x] Dia 2 concluído
* [x] Dia 3 concluído
* [x] Dia 4 concluído
* [x] Dia 5 concluído
* [x] Dia 6 concluído
* [x] Dia 7 concluído
* [x] Dia 8 concluído
* [x] Dia 9 concluído
* [x] Dia 10 concluído
* [x] Dia 11 concluído
* [x] Dia 12 concluído
* [x] Dia 13 concluído
* [x] Dia 14 concluído
* [x] Dia 15 concluído
* [x] Dia 16 concluído
* [x] Dia 17 concluído
* [x] Dia 18 concluído
* [x] Dia 19 concluído
* [x] Dia 20 concluído
* [x] Dia 21 concluído
* [x] Dia 22 concluído
* [x] Dia 23 concluído
* [x] Dia 24 concluído
* [x] Dia 25 concluído
* [x] Dia 26 concluído
* [x] Dia 27 concluído
* [x] Dia 28 concluído
* [x] Dia 29 concluído
* [X] Dia 30 concluído
* [x] Dia 31 concluído
* [x] Dia 32 concluído
* [X] Dia 33 concluído
* [X] Dia 34 concluído
* [X] Dia 35 concluído
* [X] Dia 36 concluído
* [X] Dia 37 concluído
* [X] Dia 38 concluído
* [X] Dia 39 concluído
* [X] Dia 40 concluído
* [X] Dia 41 concluído
* [X] Dia 42 concluído
* [X] Dia 43 concluído
* [X] Dia 44 concluído
* [X] Dia 45 concluído
* [X] Dia 46 concluído
* [X] Dia 47 concluído
* [X] Dia 48 concluído
* [X] Dia 49 concluído
* [X] Dia 50 concluído
* [X] Dia 51 concluído
* [X] Dia 52 concluído
* [X] Dia 53 concluído
* [X] Dia 54 concluído
* [X] Dia 55 concluído
* [X] Dia 56 concluído
* só falta mais 144 dias de estudo... pouco né?

* [X] Isso acima não é a quantidade real de dias de estudo em java, já que já estudo esta linguagem a mais de 5 meses. Essa contagem serve para demonstrar a contagem de dias que venho nesse arquivo markdown documentar os estudos.]

* Esse repositorio é a continuação do meu repositorio Java padrão como uma forma de organização por topicos.


## 📅 Dia 44


### Agora estou aprendendo sobre StringBuilder, StringBuffer e String Padrão e a diferença entre elas.

### A String padrão é bem comum para registrar variaveis por exemplo: String name = "Gabriel" mas em cenario profissional ela não é tão performatica

### Até porque ela é muito mais muito lenta... Imagina que você trabalha na amazon ou outra empresa e precisa estar constantemente atualizando e adicionando novas palavras a uma variavel para mostra-la de maneira dinamica para diversas pessoas imagine então este codigo:


```text id="n0s9ci"

package work.with.strings.utilitary.classes;

public class StringBuilder {

	public static void main(String[] args) {
		String start = System.currentTimeMillis();
		concatString(30_000)
		String finish = System.currentTimeMillis();
		
		System.out.println("Este é o tempo que demorou: " + (finish - start) + " ms")
	
	
		
		public void concatString(int size) {
	
		String text = ""
		
		for (i = 0; i <= size; i++) {
			text += i
		}	
	}
		
	}
	
}
```


### Nesse exemplo a variavel size começa tendo nenhum valor e a variavel i vai atribuindo valores a string, na primeira volta size que era "" agora vai ser "0", depois passa a ser "01", "012", "0123" e assim em diante.

### nesse exemplo uma string normal demorarias cerca de 9 segundo e isso em aplicação real custa muito. Pra isso foi criado o String Builder que praticamente zera esse tempo de demora.


### Então temos o String builder que tem uma sintaxe um pouco diferente:

```text id="n0s9ci"

public class StringBuilder {

	public static void main(String[] args) {
		String start = System.currentTimeMillis();
		concatString(30_000)
		String finish = System.currentTimeMillis();
		
		System.out.println("Este é o tempo que demorou: " + (finish - start) + " ms")
	
	
		
		public void concatString(int size) {
		
		StringBuilder sb = new StringBuilder(size)
	
		for (i = 0; i <= size; i++) {
			sb.append(i)
		}	
	}
		
	}
	
}
```


### Nesse caso o seu tempo de espera é 14 ms em média


### Já o StringBuffer ele é mais para uso em ambientes especificos que demandam uma alta adição em strings ou variaveis e pode perder feio para o StringBuilder em ambientes improprios ao uso dele.

### Ele tem a mesma sintaxe do string builder mas deve ser usado em ocasiões diferentes:

```text id="n0s9ci"


public class StringBuilder {

	public static void main(String[] args) {
		String start = System.currentTimeMillis();
		concatString(300_000)
		String finish = System.currentTimeMillis();
		
		System.out.println("Este é o tempo que demorou: " + (finish - start) + " ms")
	
	
		
		public void concatString(int size) {
		
		StringBuffer sb = new StringBuffer(size);
	
		for (i = 0; i <= size; i++) {
			sb.append(i);
		}	
	}
		
	}
	
}
``` 



### Mas no uso diario a recomendação é usar Strings normais porque adicionar mais complexidade a um programa é basicamente dobrar o número de problemas que você terá que resolver no futuro e dobrar a dor de cabeça também kkkkk



## 📅 Dia 45

### 📅 Date — Manipulação de datas no Java

A classe `Date`, pertencente ao pacote `java.util`, é utilizada para representar instantes específicos no tempo dentro do Java.

Com ela, podemos armazenar, consultar, comparar e manipular datas e horários.

Para utilizá-la, precisamos importar:

```java
import java.util.Date;
```

## 1. Como funciona a classe Date?

Internamente, um objeto `Date` representa um instante no tempo através de um valor numérico do tipo `long`.

Esse valor corresponde à quantidade de milissegundos decorridos desde **1º de janeiro de 1970, às 00:00:00 UTC**, também conhecido como Unix Epoch (ou Java Epoch).

Por exemplo:

```java
Date dataAtual = new Date();

System.out.println(dataAtual);
```

Ao instanciar `Date` sem argumentos, o Java obtém o instante atual do sistema e armazena sua representação em milissegundos.

Uma representação simplificada seria:

```java
long milissegundos = System.currentTimeMillis();

Date data = new Date(milissegundos);
```

Observe que `System.currentTimeMillis()` retorna um `long` contendo a quantidade de milissegundos desde a Epoch.

## 2. Obtendo os milissegundos com getTime()

O método `getTime()` retorna a representação numérica do instante armazenado no objeto, em milissegundos.

```java
Date data = new Date();

long milissegundos = data.getTime();

System.out.println("Milissegundos: " + milissegundos);
```

**Na prática:**

Esse método é bastante útil quando precisamos realizar cálculos envolvendo tempo, como descobrir a diferença entre duas datas.

Por exemplo, podemos calcular quantos milissegundos existem entre dois instantes.

```java
Date inicio = new Date();

// Simulando a passagem de tempo
Date fim = new Date();

long diferenca = fim.getTime() - inicio.getTime();

System.out.println("Diferença: " + diferenca + " milissegundos");
```

## 3. Modificando uma data com setTime()

O método `setTime()` permite modificar o instante armazenado em um objeto `Date`.

Ele recebe um valor `long` representando os milissegundos desde a Epoch.

```java
Date data = new Date();

data.setTime(0);

System.out.println(data);
```

Nesse exemplo, estamos definindo o instante como 1º de janeiro de 1970, às 00:00:00 UTC.

**Importante:** `Date` é uma classe mutável. Isso significa que podemos alterar o estado de um objeto depois de sua criação.

## 4. Comparando datas

A classe `Date` disponibiliza métodos para comparar dois instantes diferentes.

### before()

Verifica se uma data acontece antes de outra.

```java
Date data1 = new Date(1000);
Date data2 = new Date(2000);

System.out.println(data1.before(data2)); // true
```

### after()

Verifica se uma data acontece depois de outra.

```java
Date data1 = new Date(1000);
Date data2 = new Date(2000);

System.out.println(data2.after(data1)); // true
```

### equals()

Verifica se dois objetos representam exatamente o mesmo instante.

```java
Date data1 = new Date(1000);
Date data2 = new Date(1000);

System.out.println(data1.equals(data2)); // true
```

### compareTo()

Compara dois objetos `Date` e retorna um valor inteiro:

- `-1`: a primeira data representa um instante anterior.
- `0`: ambas representam o mesmo instante.
- `1`: a primeira data representa um instante posterior.

```java
Date data1 = new Date(1000);
Date data2 = new Date(2000);

System.out.println(data1.compareTo(data2)); // -1
```

## 5. Formatando datas com SimpleDateFormat

Por padrão, imprimir um objeto `Date` pode apresentar uma representação textual que nem sempre é adequada para uma aplicação.

Para personalizar a apresentação, podemos utilizar a classe `SimpleDateFormat`, pertencente ao pacote `java.text`.

```java
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Date dataAtual = new Date();

        SimpleDateFormat formatador =
                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        String dataFormatada = formatador.format(dataAtual);

        System.out.println(dataFormatada);
    }
}
```

**Entendendo os padrões utilizados:**

| Padrão | Significado |
|---|---|
| `dd` | Dia do mês |
| `MM` | Mês |
| `yyyy` | Ano com quatro dígitos |
| `HH` | Hora no formato 24 horas |
| `mm` | Minutos |
| `ss` | Segundos |

Atenção: `MM` representa meses, enquanto `mm` representa minutos.

### 5.1 Convertendo String para Date com parse()

Também podemos realizar o processo inverso: converter uma String contendo uma data para um objeto `Date`.

Para isso, utilizamos o método `parse()`.

```java
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat formatador =
                new SimpleDateFormat("dd/MM/yyyy");

        String dataTexto = "15/12/2026";

        Date dataConvertida = formatador.parse(dataTexto);

        System.out.println(dataConvertida);
    }
}
```

Nesse exemplo, o método `parse()` interpreta o texto conforme o padrão definido no `SimpleDateFormat` e retorna um objeto `Date`.

O método pode lançar `ParseException` quando não consegue interpretar a String.

**Observação:** `SimpleDateFormat` não é thread-safe, ou seja, não é recomendado compartilhar a mesma instância entre várias threads simultaneamente.

## 6. Convertendo milissegundos em segundos, minutos e horas

Como `Date` trabalha com milissegundos, podemos realizar conversões utilizando operações matemáticas.

Considere:

- 1 segundo = 1.000 milissegundos.
- 1 minuto = 60.000 milissegundos.
- 1 hora = 3.600.000 milissegundos.
- 1 dia = 86.400.000 milissegundos.

Exemplo prático:

```java
Date inicio = new Date();

// Código sendo executado...

Date fim = new Date();

long diferenca = fim.getTime() - inicio.getTime();

long segundos = diferenca / 1000;

System.out.println("Tempo decorrido: " + segundos + " segundos");
```

Esse conceito pode ser utilizado para medir intervalos de tempo, calcular durações e verificar quanto tempo passou entre dois eventos.

## 7. Observações importantes sobre Date

Apesar de ainda ser possível utilizar `java.util.Date`, essa classe é considerada uma API legada para manipulação de datas.

Algumas limitações importantes:

- É mutável: seus valores podem ser modificados após a instanciação.
- Não oferece métodos modernos e intuitivos para manipulação de datas.
- Não armazena informações de fuso horário. Ela representa um instante específico, independentemente da região.
- Seus métodos antigos de manipulação de componentes da data, como `getYear()` e `getMonth()`, são considerados obsoletos (*deprecated*).

Por esse motivo, em aplicações modernas, recomenda-se utilizar a API `java.time`, introduzida no Java 8.

### 7.1 Alternativas modernas

| Classe | Finalidade |
|---|---|
| `LocalDate` | Representar uma data sem horário. |
| `LocalTime` | Representar um horário sem data. |
| `LocalDateTime` | Representar data e horário sem fuso horário. |
| `ZonedDateTime` | Representar data e horário com fuso horário. |
| `Instant` | Representar um instante específico na linha do tempo. |

Exemplo utilizando `LocalDate`:

```java
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LocalDate dataAtual = LocalDate.now();

        System.out.println(dataAtual);
    }
}
```

Diferentemente de `Date`, as classes modernas da API `java.time` são, em geral, imutáveis e oferecem operações mais seguras e intuitivas.

---

## 8. Exercícios práticos

Para consolidar o conhecimento sobre `Date`, experimente desenvolver os seguintes exercícios:

**Exercício 1 — Comparador de datas**

Desenvolva um programa que receba duas datas e informe qual delas representa o instante mais antigo.

Requisitos:
- Instanciar dois objetos `Date`.
- Utilizar `before()` e `after()`.
- Identificar quando ambas representam o mesmo instante.

**Exercício 2 — Calculadora de tempo**

Desenvolva um programa que calcule a diferença entre dois instantes.

Requisitos:
- Obter os milissegundos utilizando `getTime()`.
- Calcular a diferença entre os instantes.
- Converter o resultado para segundos, minutos e horas.

**Exercício 3 — Formatador de datas**

Desenvolva um programa que receba uma data no formato `dd/MM/yyyy` e converta essa String para um objeto `Date`.

Requisitos:
- Utilizar `SimpleDateFormat`.
- Realizar a conversão com `parse()`.
- Exibir a data em outro formato utilizando `format()`.

**Exercício 4 — Sistema de registro**

Desenvolva um pequeno sistema que registre o instante de criação de determinados objetos.

Requisitos:
- Cada objeto deverá possuir uma data de criação.
- O sistema deverá registrar o instante utilizando `Date`.
- Deverá ser possível consultar quanto tempo passou desde a criação de cada objeto.

---

**Conclusão**

A classe `Date` é importante para compreender como o Java representa instantes no tempo e como podemos trabalhar com milissegundos, comparações e conversões.

Mesmo sendo uma classe legada, entender seu funcionamento ajuda a compreender conceitos fundamentais que também aparecem em APIs modernas, sistemas de banco de dados, aplicações web e sistemas distribuídos.


## 📅 Dia 46


### 📅 Calendar — Manipulação de datas no Java
### A classe Calendar, pertencente ao pacote java.util, permite manipular datas e horários, possibilitando obter, modificar e adicionar valores como dias, meses, anos, horas e minutos.

## Diferentemente da classe Date, que representa um instante específico em milissegundos, Calendar oferece métodos para trabalhar diretamente com os componentes de uma data.

## Para utilizá-la, precisamos importar:
## import java.util.Calendar;


## 1. Instanciando um Calendar
### Para criar um objeto Calendar, utilizamos o método estático getInstance().
## Calendar calendario = Calendar.getInstance();

## System.out.println(calendario.getTime());


## O método getInstance() retorna um calendário configurado de acordo com o fuso horário e a localidade padrão do sistema.
## 2. Obtendo informações com get()
## O método get() permite recuperar informações específicas do calendário.

### Para isso, utilizamos constantes disponibilizadas pela própria classe Calendar.
## Calendar calendario = Calendar.getInstance();

## int ano = calendario.get(Calendar.YEAR);
## int mes = calendario.get(Calendar.MONTH);
## int dia = calendario.get(Calendar.DAY_OF_MONTH);

## System.out.println("Ano: " + ano);
## System.out.println("Mês: " + (mes + 1));
## System.out.println("Dia: " + dia);


### Principais constantes:
## Constante	Informação
## YEAR	Ano
## MONTH	Mês
## DAY_OF_MONTH	Dia do mês
## DAY_OF_WEEK	Dia da semana
## HOUR	Hora no formato 12 horas
## HOUR_OF_DAY	Hora no formato 24 horas
## MINUTE	Minutos
## SECOND	Segundos
### Atenção: Calendar.MONTH começa em zero. Portanto, janeiro é representado por 0 e dezembro por 11. Por isso, geralmente adicionamos +1 ao recuperar o mês.
## 3. Modificando datas com set()
### O método set() permite modificar um componente específico do calendário.
### Calendar calendario = Calendar.getInstance();

### calendario.set(Calendar.YEAR, 2025);
### calendario.set(Calendar.MONTH, Calendar.JANUARY);
### calendario.set(Calendar.DAY_OF_MONTH, 15);

### System.out.println(calendario.getTime());


### Nesse exemplo, modificamos o calendário para representar 15 de janeiro de 2025.

## Também podemos definir vários componentes de uma vez:
### calendario.set(2025, Calendar.JANUARY, 15);


## 4. Adicionando e subtraindo datas com add()
### O método add() permite adicionar ou subtrair valores de um componente do calendário.
### Calendar calendario = Calendar.getInstance();

### // Adicionando 5 dias
### calendario.add(Calendar.DAY_OF_MONTH, 5);

### // Subtraindo 2 meses
### calendario.add(Calendar.MONTH, -2);

### System.out.println(calendario.getTime());


## Observe que podemos utilizar valores negativos para subtrair tempo.

### Esse método também considera automaticamente mudanças de mês e ano.
## 5. Diferença entre add() e roll()
## Ambos permitem modificar valores, mas possuem comportamentos diferentes.
## - add(): modifica o campo e ajusta os campos maiores quando necessário.
## -roll(): modifica o campo sem alterar os campos maiores.
###Exemplo:
## Calendar calendario = Calendar.getInstance();

## calendario.set(2026, Calendar.DECEMBER, 15);

## calendario.roll(Calendar.MONTH, 1);

## System.out.println(calendario.getTime());


## Nesse caso, o mês será alterado sem incrementar o ano.
## 6. Convertendo Calendar para Date
## Podemos obter um objeto Date a partir de um Calendar utilizando getTime().
## Calendar calendario = Calendar.getInstance();

## Date data = calendario.getTime();

## System.out.println(data);


### Também podemos realizar o processo inverso utilizando setTime():
## Date data = new Date();

## Calendar calendario = Calendar.getInstance();

## calendario.setTime(data);


### 7. Observações importantes
## Assim como Date, Calendar é uma API legada. Apesar de oferecer mais recursos para manipulação de componentes de datas, a API moderna java.time é recomendada para novos projetos.

### Algumas características:
## - Calendar é mutável.
## - Os meses começam em zero.
## - Permite adicionar, remover e modificar componentes de datas.
## - Considera informações de fuso horário.
## Alternativa moderna: LocalDate, LocalTime, LocalDateTime e ZonedDateTime.



##  📅 Dia 47
 

# 🗓️ DateFormat — Formatação de datas no Java

A classe `DateFormat`, pertencente ao pacote `java.text`, é utilizada para formatar e interpretar datas no Java.

Com ela, podemos converter objetos `Date` em `String` e também converter textos contendo datas em objetos `Date`.

Para utilizá-la, precisamos importar:

```java
import java.text.DateFormat;
import java.util.Date;
```

## 1. Instanciando um DateFormat

A classe `DateFormat` é abstrata. Por isso, não podemos instanciá-la diretamente utilizando `new`.

Para obter uma instância, utilizamos seus métodos estáticos, como `getDateInstance()`.

```java
DateFormat formatador = DateFormat.getDateInstance();

Date dataAtual = new Date();

System.out.println(formatador.format(dataAtual));
```

O método `getDateInstance()` retorna um formatador de datas conforme a configuração regional padrão do sistema.

## 2. Tipos de formatação

Podemos escolher diferentes estilos de formatação utilizando as constantes da classe `DateFormat`.

| Constante | Descrição |
|---|---|
| `SHORT` | Formato curto |
| `MEDIUM` | Formato intermediário |
| `LONG` | Formato longo |
| `FULL` | Formato completo |

Exemplo:

```java
Date dataAtual = new Date();

DateFormat curto = DateFormat.getDateInstance(DateFormat.SHORT);
DateFormat medio = DateFormat.getDateInstance(DateFormat.MEDIUM);
DateFormat longo = DateFormat.getDateInstance(DateFormat.LONG);
DateFormat completo = DateFormat.getDateInstance(DateFormat.FULL);

System.out.println(curto.format(dataAtual));
System.out.println(medio.format(dataAtual));
System.out.println(longo.format(dataAtual));
System.out.println(completo.format(dataAtual));
```

Cada formatador apresenta a mesma data com um nível diferente de detalhamento.

## 3. Formatando data e horário

Além de formatar datas, podemos utilizar `getDateTimeInstance()` para formatar data e horário simultaneamente.

```java
Date dataAtual = new Date();

DateFormat formatador = DateFormat.getDateTimeInstance(
        DateFormat.SHORT,
        DateFormat.MEDIUM
);

System.out.println(formatador.format(dataAtual));
```

Nesse exemplo, utilizamos `SHORT` para a data e `MEDIUM` para o horário.

Também podemos utilizar `getTimeInstance()` quando desejamos formatar somente o horário.

```java
DateFormat horario = DateFormat.getTimeInstance(DateFormat.MEDIUM);

System.out.println(horario.format(new Date()));
```

## 4. Convertendo String para Date com parse()

O método `parse()` permite interpretar uma String contendo uma data e convertê-la em um objeto `Date`.

```java
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws ParseException {

        DateFormat formatador = DateFormat.getDateInstance(DateFormat.SHORT);

        String dataTexto = "15/12/2026";

        Date dataConvertida = formatador.parse(dataTexto);

        System.out.println(dataConvertida);
    }
}
```

O método `parse()` utiliza o padrão esperado pelo formatador para interpretar a String.

**Atenção:** o formato de entrada depende da configuração regional e do estilo escolhido. Se precisar definir um padrão exato, podemos utilizar `SimpleDateFormat`.

## 5. Diferença entre DateFormat e SimpleDateFormat

Embora ambas pertençam ao pacote `java.text`, existem diferenças importantes:

| DateFormat | SimpleDateFormat |
|---|---|
| Classe abstrata | Classe concreta |
| Oferece estilos predefinidos | Permite definir padrões personalizados |
| Utiliza métodos como `getDateInstance()` | Utiliza padrões como `dd/MM/yyyy` |
| Boa opção para formatações regionais | Útil quando precisamos controlar o formato exato |

Exemplo de um padrão personalizado:

```java
SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy");

System.out.println(formatador.format(new Date()));
```

## 6. Observações importantes

- `DateFormat` é uma classe abstrata.
- Seus métodos `format()` e `parse()` permitem converter entre `Date` e `String`.
- Os estilos de formatação podem variar conforme a localidade do sistema.
- `DateFormat` não é thread-safe: não é recomendado compartilhar a mesma instância entre várias threads simultaneamente.
- Para aplicações modernas, recomenda-se utilizar a API `java.time`, especialmente `DateTimeFormatter`.

### Exemplo moderno com DateTimeFormatter

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        LocalDate data = LocalDate.now();

        DateTimeFormatter formatador =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(data.format(formatador));
    }
}
```

---


**Conclusão**

A classe `DateFormat` facilita a apresentação e interpretação de datas no Java, permitindo trabalhar com diferentes estilos de formatação e configurações regionais.

Seu entendimento complementa o estudo das classes `Date` e `Calendar`, além de preparar o caminho para a API moderna `java.time`.


## 📅 Dia 48 

# 🌎 Internacionalização de Datas com Locale no Java

A classe `Locale`, pertencente ao pacote `java.util`, permite representar configurações regionais, como idioma e país.

Quando trabalhamos com datas, ela permite adaptar sua apresentação conforme a região do usuário.

Por exemplo, uma mesma data pode ser apresentada de maneiras diferentes:

| Região | Formato |
|---|---|
| Brasil | `15/12/2026` |
| Estados Unidos | `12/15/2026` |
| Alemanha | `15.12.2026` |

## 1. Instanciando um Locale

Podemos criar um objeto `Locale` informando o idioma e o país.

```java
Locale brasil = new Locale("pt", "BR");
Locale estadosUnidos = new Locale("en", "US");
Locale alemanha = new Locale("de", "DE");
```

- `pt`: idioma português.
- `BR`: país Brasil.
- `en`: idioma inglês.
- `US`: país Estados Unidos.

## 2. Internacionalizando datas com DateFormat

Podemos combinar `Locale` com `DateFormat` para apresentar uma mesma data conforme diferentes configurações regionais.

```java
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Date dataAtual = new Date();

        DateFormat brasil = DateFormat.getDateInstance(
                DateFormat.FULL, new Locale("pt", "BR"));

        DateFormat estadosUnidos = DateFormat.getDateInstance(
                DateFormat.FULL, new Locale("en", "US"));

        DateFormat alemanha = DateFormat.getDateInstance(
                DateFormat.FULL, new Locale("de", "DE"));

        System.out.println("Brasil: " + brasil.format(dataAtual));
        System.out.println("EUA: " + estadosUnidos.format(dataAtual));
        System.out.println("Alemanha: " + alemanha.format(dataAtual));
    }
}
```

O `Locale` informa ao `DateFormat` qual configuração regional utilizar, adaptando a apresentação da data, incluindo nomes dos meses e dias da semana.

## 3. Utilizando constantes de Locale

A classe `Locale` disponibiliza constantes para algumas localidades comuns.

```java
Locale brasil = Locale.of("pt", "BR");
Locale estadosUnidos = Locale.US;
Locale reinoUnido = Locale.UK;
Locale japao = Locale.JAPAN;
```

Também podemos utilizar `getDefault()` para recuperar a configuração regional padrão da JVM.

```java
Locale localidade = Locale.getDefault();

System.out.println(localidade);
```

**Observação:** `Locale.of()` está disponível a partir do Java 19. Em versões anteriores, podemos utilizar `new Locale("pt", "BR")`.

## 4. Formatando data e horário com Locale

Também podemos internacionalizar datas e horários simultaneamente utilizando `getDateTimeInstance()`.

```java
Date dataAtual = new Date();

DateFormat formatador = DateFormat.getDateTimeInstance(
        DateFormat.FULL,
        DateFormat.SHORT,
        Locale.US
);

System.out.println(formatador.format(dataAtual));
```

- `FULL`: apresenta a data com maior detalhamento.
- `SHORT`: apresenta o horário de forma resumida.
- `Locale.US`: utiliza as convenções regionais dos Estados Unidos.

## 5. Utilizando Locale com a API moderna java.time

Em aplicações modernas, podemos combinar `Locale` com `DateTimeFormatter`.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        LocalDate data = LocalDate.now();

        DateTimeFormatter formatador = DateTimeFormatter
                .ofPattern("EEEE, dd 'de' MMMM 'de' yyyy",
                        new Locale("pt", "BR"));

        System.out.println(data.format(formatador));
    }
}
```

Nesse exemplo, os nomes dos dias da semana e dos meses são apresentados em português.

## 6. Observações importantes

- `Locale` não modifica o instante armazenado em `Date`.
- Idioma e país são informações diferentes.
- A internacionalização permite adaptar aplicações a diferentes regiões.
- `Locale` pode ser utilizado com `DateFormat`, `SimpleDateFormat` e `DateTimeFormatter`.
- Em aplicações modernas, recomenda-se utilizar `Locale` junto à API `java.time`.

---

**Conclusão**

A classe `Locale` permite adaptar aplicações Java a diferentes idiomas e regiões, tornando a apresentação de informações mais adequada para cada usuário. É um conceito importante para aplicações internacionais, sistemas web e softwares que atendem usuários de diferentes países.

## 📅 Dia 49 

# 🌎 Internacionalização de Números com Locale no Java

A classe `Locale`, pertencente ao pacote `java.util`, também pode ser utilizada para internacionalizar números, adaptando sua representação conforme as convenções de cada país.

Isso é importante porque diferentes regiões utilizam símbolos e separadores diferentes para representar números.

Por exemplo, o número `1234567.89` pode ser apresentado de maneiras diferentes:

| Região | Representação |
|---|---|
| Brasil | `1.234.567,89` |
| Estados Unidos | `1,234,567.89` |
| Alemanha | `1.234.567,89` |

## 1. Utilizando NumberFormat

A classe `NumberFormat`, pertencente ao pacote `java.text`, permite formatar números de acordo com as configurações regionais definidas por um `Locale`.

Para utilizá-la, precisamos importar:

```java
import java.text.NumberFormat;
import java.util.Locale;
```

Exemplo:

```java
double valor = 1234567.89;

NumberFormat brasil = NumberFormat.getInstance(new Locale("pt", "BR"));
NumberFormat estadosUnidos = NumberFormat.getInstance(Locale.US);
NumberFormat alemanha = NumberFormat.getInstance(Locale.GERMANY);

System.out.println("Brasil: " + brasil.format(valor));
System.out.println("Estados Unidos: " + estadosUnidos.format(valor));
System.out.println("Alemanha: " + alemanha.format(valor));
```

O método `getInstance()` retorna um formatador numérico configurado conforme a localidade informada.

## 2. Formatando valores monetários

Além de números comuns, podemos utilizar `NumberFormat` para representar valores monetários.

Para isso, utilizamos o método `getCurrencyInstance()`.

```java
double valor = 1500.50;

NumberFormat brasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
NumberFormat estadosUnidos = NumberFormat.getCurrencyInstance(Locale.US);
NumberFormat japao = NumberFormat.getCurrencyInstance(Locale.JAPAN);

System.out.println("Brasil: " + brasil.format(valor));
System.out.println("Estados Unidos: " + estadosUnidos.format(valor));
System.out.println("Japão: " + japao.format(valor));
```

Cada localidade apresenta o valor utilizando os símbolos e padrões monetários correspondentes.

## 3. Formatando porcentagens

Também podemos formatar valores como porcentagens utilizando `getPercentInstance()`.

```java
double taxa = 0.25;

NumberFormat brasil = NumberFormat.getPercentInstance(new Locale("pt", "BR"));

System.out.println(brasil.format(taxa));
```

**Resultado:** `25%`

O método interpreta o valor decimal como uma proporção e multiplica sua representação por 100, acrescentando o símbolo `%`.

## 4. Controlando casas decimais

A classe `NumberFormat` disponibiliza métodos para controlar a quantidade de casas decimais exibidas.

```java
double valor = 123.456789;

NumberFormat formatador = NumberFormat.getInstance(new Locale("pt", "BR"));

formatador.setMinimumFractionDigits(2);
formatador.setMaximumFractionDigits(4);

System.out.println(formatador.format(valor));
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `setMinimumFractionDigits()` | Define a quantidade mínima de casas decimais. |
| `setMaximumFractionDigits()` | Define a quantidade máxima de casas decimais. |
| `setMinimumIntegerDigits()` | Define a quantidade mínima de dígitos inteiros. |
| `setMaximumIntegerDigits()` | Define a quantidade máxima de dígitos inteiros. |

## 5. Convertendo String para número com parse()

Também podemos realizar o processo inverso, convertendo uma `String` formatada em um objeto numérico.

Para isso, utilizamos o método `parse()`.

```java
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws ParseException {

        NumberFormat formatador = NumberFormat.getInstance(new Locale("pt", "BR"));

        String valorTexto = "1.234,56";

        Number valorConvertido = formatador.parse(valorTexto);

        System.out.println(valorConvertido);
    }
}
```

O método `parse()` interpreta a String conforme as convenções regionais do formatador e retorna um objeto do tipo `Number`.

A partir dele, podemos obter valores numéricos específicos:

```java
double valor = valorConvertido.doubleValue();
int inteiro = valorConvertido.intValue();
```

**Atenção:** a interpretação da String depende do `Locale` utilizado. Uma entrada formatada para o Brasil pode ser interpretada incorretamente se utilizarmos as convenções dos Estados Unidos.

## 6. Observações importantes

- `NumberFormat` é uma classe abstrata, portanto utilizamos seus métodos estáticos para obter instâncias.
- `getInstance()` formata números comuns.
- `getCurrencyInstance()` formata valores monetários.
- `getPercentInstance()` formata porcentagens.
- `parse()` converte textos em valores numéricos.
- O `Locale` determina os separadores decimais, agrupamentos de milhares e convenções regionais.

**Conclusão**

A internacionalização de números com `Locale` e `NumberFormat` permite desenvolver aplicações capazes de apresentar valores numéricos, monetários e percentuais de acordo com as convenções de diferentes países, tornando a experiência do usuário mais consistente e adequada à sua região.


## 📅 Dia 50

# 💰 Internacionalização de Moedas com Locale no Java

A internacionalização de moedas permite representar valores monetários de acordo com as convenções de cada país, considerando símbolos, códigos e padrões de formatação.

No Java, podemos utilizar a classe `NumberFormat`, pertencente ao pacote `java.text`, em conjunto com `Locale`, para formatar valores monetários.

## 1. Utilizando getCurrencyInstance()

O método `getCurrencyInstance()` retorna um formatador configurado para representar valores monetários de acordo com a localidade informada.

```java
import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        double valor = 1500.50;

        NumberFormat brasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        NumberFormat estadosUnidos = NumberFormat.getCurrencyInstance(Locale.US);
        NumberFormat japao = NumberFormat.getCurrencyInstance(Locale.JAPAN);

        System.out.println("Brasil: " + brasil.format(valor));
        System.out.println("Estados Unidos: " + estadosUnidos.format(valor));
        System.out.println("Japão: " + japao.format(valor));
    }
}
```

Cada `Locale` determina como o valor será apresentado, incluindo o símbolo monetário e os separadores numéricos.

Exemplos de representações:

| País | Moeda | Símbolo |
|---|---|---|
| Brasil | Real | R$ |
| Estados Unidos | Dólar | US$ |
| Japão | Iene | ¥ |
| Alemanha | Euro | € |
| Reino Unido | Libra | £ |

## 2. Obtendo informações sobre a moeda com Currency

Além de formatar valores, podemos utilizar a classe `Currency`, pertencente ao pacote `java.util`, para obter informações sobre a moeda associada a uma localidade.

```java
import java.util.Currency;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Currency moedaBrasil = Currency.getInstance(new Locale("pt", "BR"));
        Currency moedaEUA = Currency.getInstance(Locale.US);

        System.out.println("Moeda brasileira: " + moedaBrasil.getCurrencyCode());
        System.out.println("Símbolo: " + moedaBrasil.getSymbol());

        System.out.println("Moeda americana: " + moedaEUA.getCurrencyCode());
        System.out.println("Símbolo: " + moedaEUA.getSymbol());
    }
}
```

Principais métodos da classe `Currency`:

| Método | Finalidade |
|---|---|
| `getInstance()` | Obtém a moeda associada a um código ou `Locale`. |
| `getCurrencyCode()` | Retorna o código ISO 4217 da moeda. |
| `getSymbol()` | Retorna o símbolo monetário. |
| `getDisplayName()` | Retorna o nome de exibição da moeda. |
| `getDefaultFractionDigits()` | Retorna a quantidade padrão de casas decimais da moeda. |

## 3. Alterando a moeda manualmente

Também podemos utilizar `setCurrency()` para definir manualmente qual moeda será utilizada pelo formatador.

```java
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        double valor = 1500.50;

        NumberFormat formatador = NumberFormat.getCurrencyInstance(Locale.US);

        formatador.setCurrency(Currency.getInstance("BRL"));

        System.out.println(formatador.format(valor));
    }
}
```

Nesse exemplo, criamos um formatador utilizando a localidade americana e alteramos sua moeda para o Real brasileiro.

**Atenção:** `setCurrency()` altera a moeda utilizada pelo formatador, mas não necessariamente altera todos os padrões de apresentação regional. Para representar corretamente uma moeda em determinada região, utilize um `Locale` compatível.

## 4. Diferença entre Locale, NumberFormat e Currency

Embora trabalhem juntos, cada classe possui uma responsabilidade diferente:

| Classe | Responsabilidade |
|---|---|
| `Locale` | Representa a localidade, como idioma e país. |
| `NumberFormat` | Formata números, valores monetários e porcentagens. |
| `Currency` | Representa informações sobre uma moeda específica. |

## 5. Observações importantes

- `getCurrencyInstance()` é utilizado para formatar valores monetários.
- `Currency` permite consultar informações sobre moedas.
- Os códigos monetários seguem o padrão ISO 4217, como `BRL`, `USD` e `EUR`.
- O `Locale` influencia os padrões regionais de apresentação.
- Para cálculos financeiros, evite utilizar `double` devido às limitações de precisão dos números de ponto flutuante. Prefira `BigDecimal`.

**Conclusão**

A internacionalização de moedas com `Locale`, `NumberFormat` e `Currency` permite desenvolver aplicações que trabalham com diferentes moedas e padrões monetários.

Esse conhecimento é especialmente importante em sistemas financeiros, lojas virtuais, plataformas de pagamento e aplicações que atendem usuários de diferentes países.


## 📅 Dia 51

# 📅 SimpleDateFormat — Formatação de Datas no Java

A classe `SimpleDateFormat`, pertencente ao pacote `java.text`, permite formatar e interpretar datas utilizando padrões personalizados.

Diferentemente de `DateFormat`, que oferece estilos predefinidos, `SimpleDateFormat` permite definir exatamente como uma data será apresentada, utilizando padrões como `dd/MM/yyyy` ou `HH:mm:ss`.

Para utilizá-la, precisamos importar:

```java
import java.text.SimpleDateFormat;
import java.util.Date;
```

## 1. Instanciando um SimpleDateFormat

Para criar um formatador, utilizamos `new SimpleDateFormat()`, informando o padrão desejado.

```java
SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy");

Date dataAtual = new Date();

System.out.println(formatador.format(dataAtual));
```

Nesse exemplo, estamos definindo que a data será apresentada com dia, mês e ano.

## 2. Principais padrões de formatação

O `SimpleDateFormat` utiliza caracteres específicos para representar cada componente da data.

| Padrão | Significado | Exemplo |
|---|---|---|
| `dd` | Dia do mês | 15 |
| `MM` | Mês | 12 |
| `yyyy` | Ano com quatro dígitos | 2026 |
| `yy` | Ano com dois dígitos | 26 |
| `HH` | Hora no formato 24 horas | 16 |
| `hh` | Hora no formato 12 horas | 04 |
| `mm` | Minutos | 30 |
| `ss` | Segundos | 45 |
| `SSS` | Milissegundos | 125 |
| `EEEE` | Nome completo do dia da semana | Tuesday |
| `MMMM` | Nome completo do mês | December |

**Atenção:** existe uma diferença importante entre letras maiúsculas e minúsculas:

- `MM` representa meses.
- `mm` representa minutos.
- `HH` representa horas no formato 24 horas.
- `hh` representa horas no formato 12 horas.

## 3. Formatando datas com format()

O método `format()` recebe um objeto `Date` e retorna uma `String` seguindo o padrão definido no formatador.

```java
SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

Date dataAtual = new Date();

String dataFormatada = formatador.format(dataAtual);

System.out.println(dataFormatada);
```

Podemos personalizar completamente a apresentação:

```java
SimpleDateFormat formatador = new SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy");

System.out.println(formatador.format(new Date()));
```

As aspas simples permitem inserir textos literais no padrão, sem que sejam interpretados como caracteres de formatação.

## 4. Convertendo String para Date com parse()

Também podemos realizar o processo inverso, convertendo uma `String` em um objeto `Date`.

Para isso, utilizamos o método `parse()`.

```java
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy");

        String dataTexto = "15/12/2026";

        Date dataConvertida = formatador.parse(dataTexto);

        System.out.println(dataConvertida);
    }
}
```

O método `parse()` interpreta o texto utilizando o padrão definido no `SimpleDateFormat` e retorna um objeto `Date`.

Caso a String não possa ser interpretada, poderá ocorrer uma `ParseException`.

## 5. Utilizando SimpleDateFormat com Locale

Também podemos utilizar `Locale` para adaptar a apresentação de datas conforme o idioma e a região.

```java
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Date dataAtual = new Date();

        SimpleDateFormat brasil = new SimpleDateFormat(
                "EEEE, dd 'de' MMMM 'de' yyyy",
                new Locale("pt", "BR")
        );

        SimpleDateFormat estadosUnidos = new SimpleDateFormat(
                "EEEE, MMMM dd, yyyy",
                Locale.US
        );

        System.out.println("Brasil: " + brasil.format(dataAtual));
        System.out.println("EUA: " + estadosUnidos.format(dataAtual));
    }
}
```

Nesse exemplo, o `Locale` determina o idioma utilizado nos nomes dos meses e dos dias da semana.

## 6. Definindo o fuso horário com setTimeZone()

O método `setTimeZone()` permite definir o fuso horário utilizado na formatação de uma data.

```java
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Main {
    public static void main(String[] args) {

        Date dataAtual = new Date();

        SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        formatador.setTimeZone(TimeZone.getTimeZone("America/Sao_Paulo"));

        System.out.println(formatador.format(dataAtual));
    }
}
```

Nesse exemplo, estamos configurando a apresentação da data para o fuso horário de São Paulo.

É importante lembrar que essa configuração altera a representação do instante, não o instante armazenado no objeto `Date`.

## 7. Observações importantes

- `SimpleDateFormat` permite criar padrões personalizados de formatação.
- `format()` converte `Date` em `String`.
- `parse()` converte `String` em `Date`.
- `Locale` permite internacionalizar os nomes dos meses e dias.
- `setTimeZone()` permite configurar o fuso horário utilizado na apresentação.
- `SimpleDateFormat` é mutável e não é thread-safe, portanto não deve ser compartilhado entre várias threads simultaneamente sem sincronização.

### Alternativa moderna: DateTimeFormatter

Em aplicações modernas, recomenda-se utilizar `DateTimeFormatter`, pertencente ao pacote `java.time.format`.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        LocalDate data = LocalDate.now();

        DateTimeFormatter formatador =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(data.format(formatador));
    }
}
```

**Conclusão**

A classe `SimpleDateFormat` permite controlar detalhadamente a apresentação e interpretação de datas no Java. Seu entendimento é importante para trabalhar com APIs legadas e compreender os mecanismos de formatação, embora `DateTimeFormatter` seja a alternativa recomendada para novos projetos.


## 📅 Dia 52

# 📅 LocalDate — Manipulação de Datas no Java

A classe `LocalDate`, pertencente ao pacote `java.time`, foi introduzida no Java 8 e permite representar e manipular datas sem armazenar informações de horário ou fuso horário.

Diferentemente de `Date` e `Calendar`, `LocalDate` faz parte da API moderna de datas do Java, oferecendo operações mais intuitivas e seguras.

Para utilizá-la, precisamos importar:

```java
import java.time.LocalDate;
```

## 1. Instanciando um LocalDate

Para obter a data atual, utilizamos o método estático `now()`.

```java
LocalDate dataAtual = LocalDate.now();

System.out.println(dataAtual);
```

Também podemos definir uma data manualmente utilizando `of()`.

```java
LocalDate data = LocalDate.of(2026, 12, 15);

System.out.println(data);
```

O método `of()` recebe três argumentos:

- Ano.
- Mês.
- Dia.

## 2. Obtendo informações com get()

Podemos recuperar componentes específicos de uma data utilizando métodos como `getYear()`, `getMonthValue()` e `getDayOfMonth()`.

```java
LocalDate data = LocalDate.now();

int ano = data.getYear();
int mes = data.getMonthValue();
int dia = data.getDayOfMonth();

System.out.println("Ano: " + ano);
System.out.println("Mês: " + mes);
System.out.println("Dia: " + dia);
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `getYear()` | Retorna o ano. |
| `getMonth()` | Retorna o mês como um `Month`. |
| `getMonthValue()` | Retorna o mês como número (1 a 12). |
| `getDayOfMonth()` | Retorna o dia do mês. |
| `getDayOfWeek()` | Retorna o dia da semana. |
| `getDayOfYear()` | Retorna o dia do ano. |
| `lengthOfMonth()` | Retorna a quantidade de dias do mês. |
| `lengthOfYear()` | Retorna a quantidade de dias do ano. |

## 3. Modificando datas com plus() e minus()

Como `LocalDate` é imutável, seus métodos não modificam diretamente o objeto original. Eles retornam uma nova instância contendo a data modificada.

Podemos adicionar ou subtrair dias, meses e anos.

```java
LocalDate data = LocalDate.now();

LocalDate futura = data.plusDays(10);
LocalDate passada = data.minusDays(5);

LocalDate proximoMes = data.plusMonths(1);
LocalDate proximoAno = data.plusYears(1);

System.out.println("Original: " + data);
System.out.println("Futura: " + futura);
System.out.println("Passada: " + passada);
System.out.println("Próximo mês: " + proximoMes);
System.out.println("Próximo ano: " + proximoAno);
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `plusDays()` | Adiciona dias. |
| `minusDays()` | Subtrai dias. |
| `plusMonths()` | Adiciona meses. |
| `minusMonths()` | Subtrai meses. |
| `plusYears()` | Adiciona anos. |
| `minusYears()` | Subtrai anos. |

## 4. Comparando datas

Podemos comparar duas datas utilizando métodos específicos da classe.

```java
LocalDate data1 = LocalDate.of(2026, 12, 15);
LocalDate data2 = LocalDate.of(2027, 1, 15);

System.out.println(data1.isBefore(data2)); // true
System.out.println(data1.isAfter(data2));  // false
System.out.println(data1.isEqual(data2));  // false
```

| Método | Finalidade |
|---|---|
| `isBefore()` | Verifica se uma data é anterior a outra. |
| `isAfter()` | Verifica se uma data é posterior a outra. |
| `isEqual()` | Verifica se duas datas representam o mesmo dia. |

## 5. Modificando componentes com with()

O método `with()` permite criar uma nova data substituindo um componente específico.

```java
LocalDate data = LocalDate.now();

LocalDate novoAno = data.withYear(2030);
LocalDate novoMes = data.withMonth(6);
LocalDate novoDia = data.withDayOfMonth(10);

System.out.println(novoAno);
System.out.println(novoMes);
System.out.println(novoDia);
```

Também podemos utilizar métodos específicos como `withYear()`, `withMonth()` e `withDayOfMonth()`.

## 6. Formatando datas com DateTimeFormatter

Para formatar um `LocalDate`, podemos utilizar a classe `DateTimeFormatter`, pertencente ao pacote `java.time.format`.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        LocalDate data = LocalDate.now();

        DateTimeFormatter formatador =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(data.format(formatador));
    }
}
```

Podemos personalizar o padrão utilizando diferentes caracteres:

| Padrão | Significado |
|---|---|
| `dd` | Dia |
| `MM` | Mês |
| `yyyy` | Ano |
| `EEEE` | Nome do dia da semana |
| `MMMM` | Nome do mês |

## 7. Calculando diferenças com Period

A classe `Period`, pertencente ao pacote `java.time`, permite calcular a diferença entre duas datas em anos, meses e dias.

```java
import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {

        LocalDate nascimento = LocalDate.of(2005, 5, 10);
        LocalDate hoje = LocalDate.now();

        Period diferenca = Period.between(nascimento, hoje);

        System.out.println("Anos: " + diferenca.getYears());
        System.out.println("Meses: " + diferenca.getMonths());
        System.out.println("Dias: " + diferenca.getDays());
    }
}
```

O método `between()` calcula o período entre a data inicial e a data final.

**Observação:** `Period` representa a diferença em componentes de calendário, não uma quantidade total de horas ou segundos.

## 8. Observações importantes

- `LocalDate` não armazena horário.
- Não armazena fuso horário.
- É imutável: operações como `plusDays()` e `minusMonths()` retornam novos objetos.
- É ideal para datas de nascimento, vencimentos, feriados e datas de compromissos.
- Faz parte da API moderna `java.time`, introduzida no Java 8.

**Conclusão**

A classe `LocalDate` oferece uma maneira moderna e segura de trabalhar com datas no Java. Seus métodos facilitam consultas, comparações, cálculos e manipulações sem as limitações das antigas classes `Date` e `Calendar`.


## 📅 Dia 53

# ⏰ LocalTime — Manipulação de Horários no Java

A classe `LocalTime`, pertencente ao pacote `java.time`, foi introduzida no Java 8 e permite representar e manipular horários sem armazenar informações de data ou fuso horário.

Diferentemente de `LocalDate`, que trabalha apenas com datas, `LocalTime` trabalha com horas, minutos, segundos e nanossegundos.

Para utilizá-la, precisamos importar:

```java
import java.time.LocalTime;
```

## 1. Instanciando um LocalTime

Para obter o horário atual, utilizamos o método estático `now()`.

```java
LocalTime horarioAtual = LocalTime.now();

System.out.println(horarioAtual);
```

Também podemos definir um horário manualmente utilizando `of()`.

```java
LocalTime horario = LocalTime.of(14, 30, 45);

System.out.println(horario);
```

O método `of()` recebe:

- Hora.
- Minuto.
- Segundo (opcional).
- Nanossegundo (opcional).

## 2. Obtendo informações com get()

Podemos recuperar componentes específicos de um horário utilizando métodos como `getHour()`, `getMinute()` e `getSecond()`.

```java
LocalTime horario = LocalTime.now();

int hora = horario.getHour();
int minuto = horario.getMinute();
int segundo = horario.getSecond();
int nanossegundo = horario.getNano();

System.out.println("Hora: " + hora);
System.out.println("Minuto: " + minuto);
System.out.println("Segundo: " + segundo);
System.out.println("Nanossegundo: " + nanossegundo);
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `getHour()` | Retorna a hora (0 a 23). |
| `getMinute()` | Retorna os minutos. |
| `getSecond()` | Retorna os segundos. |
| `getNano()` | Retorna os nanossegundos. |

## 3. Adicionando e subtraindo horários

Podemos adicionar ou subtrair horas, minutos, segundos e nanossegundos utilizando métodos específicos.

```java
LocalTime horario = LocalTime.of(14, 30);

LocalTime futuro = horario.plusHours(2);
LocalTime passado = horario.minusMinutes(15);

System.out.println("Original: " + horario);
System.out.println("Futuro: " + futuro);
System.out.println("Passado: " + passado);
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `plusHours()` | Adiciona horas. |
| `minusHours()` | Subtrai horas. |
| `plusMinutes()` | Adiciona minutos. |
| `minusMinutes()` | Subtrai minutos. |
| `plusSeconds()` | Adiciona segundos. |
| `minusSeconds()` | Subtrai segundos. |
| `plusNanos()` | Adiciona nanossegundos. |
| `minusNanos()` | Subtrai nanossegundos. |

**Importante:** `LocalTime` é imutável. Esses métodos retornam novos objetos, sem modificar o horário original.

## 4. Comparando horários

Podemos comparar dois horários utilizando métodos específicos.

```java
LocalTime horario1 = LocalTime.of(10, 30);
LocalTime horario2 = LocalTime.of(15, 45);

System.out.println(horario1.isBefore(horario2)); // true
System.out.println(horario1.isAfter(horario2));  // false
System.out.println(horario1.equals(horario2));   // false
```

| Método | Finalidade |
|---|---|
| `isBefore()` | Verifica se um horário é anterior a outro. |
| `isAfter()` | Verifica se um horário é posterior a outro. |
| `equals()` | Verifica se dois horários são iguais. |

## 5. Modificando componentes com with()

O método `with()` permite criar um novo horário substituindo um componente específico.

```java
LocalTime horario = LocalTime.of(14, 30, 45);

LocalTime novaHora = horario.withHour(18);
LocalTime novoMinuto = horario.withMinute(15);
LocalTime novoSegundo = horario.withSecond(0);

System.out.println(novaHora);
System.out.println(novoMinuto);
System.out.println(novoSegundo);
```

Principais métodos:

| Método | Finalidade |
|---|---|
| `withHour()` | Substitui a hora. |
| `withMinute()` | Substitui os minutos. |
| `withSecond()` | Substitui os segundos. |
| `withNano()` | Substitui os nanossegundos. |

## 6. Formatando horários com DateTimeFormatter

Para formatar um `LocalTime`, podemos utilizar a classe `DateTimeFormatter`, pertencente ao pacote `java.time.format`.

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        LocalTime horario = LocalTime.now();

        DateTimeFormatter formatador =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println(horario.format(formatador));
    }
}
```

Principais padrões:

| Padrão | Significado |
|---|---|
| `HH` | Hora no formato 24 horas. |
| `hh` | Hora no formato 12 horas. |
| `mm` | Minutos. |
| `ss` | Segundos. |
| `SSS` | Fração de segundo em milissegundos. |
| `a` | Indicador AM/PM. |

## 7. Calculando diferenças com Duration

A classe `Duration`, pertencente ao pacote `java.time`, permite calcular intervalos entre dois horários.

```java
import java.time.Duration;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        LocalTime inicio = LocalTime.of(8, 0);
        LocalTime fim = LocalTime.of(12, 30);

        Duration diferenca = Duration.between(inicio, fim);

        System.out.println("Horas: " + diferenca.toHours());
        System.out.println("Minutos: " + diferenca.toMinutes());
        System.out.println("Segundos: " + diferenca.toSeconds());
    }
}
```

O método `between()` calcula a duração entre o horário inicial e o final.

Nesse exemplo, o resultado será de 4 horas e 30 minutos.

**Observação:** `Duration` calcula uma duração entre instantes ou horários. Para intervalos que atravessam a meia-noite, considere também a data utilizando `LocalDateTime`.

## 8. Observações importantes

- `LocalTime` não armazena datas.
- Não armazena fuso horário.
- Trabalha com precisão de nanossegundos.
- É imutável: suas operações retornam novas instâncias.
- É ideal para horários de funcionamento, agendamentos e registros de horários.
- Faz parte da API moderna `java.time`, introduzida no Java 8.

**Conclusão**

A classe `LocalTime` permite trabalhar com horários de maneira simples e segura, oferecendo métodos para consultar, comparar, formatar e realizar cálculos envolvendo horas, minutos e segundos.


## 📅 Dia 54

# LocalDateTime no Java

A classe `LocalDateTime`, do pacote `java.time`, representa uma data e um horário juntos, sem armazenar informações sobre fuso horário.

Ela é muito útil quando precisamos trabalhar com informações como:

- Data e horário de uma reunião.
- Data e horário de criação de um registro.
- Agendamento de eventos.
- Horário de início e término de uma atividade.

Diferentemente de `LocalDate` e `LocalTime`, que representam apenas uma parte da informação, `LocalDateTime` combina as duas.

## 1. Criando um LocalDateTime

Para utilizar a classe, precisamos importá-la:

```java
import java.time.LocalDateTime;
```

Existem algumas maneiras de criar um objeto `LocalDateTime`.

### Utilizando now()

O método `now()` retorna a data e o horário atuais do sistema:

```java
LocalDateTime agora = LocalDateTime.now();

System.out.println(agora);
```

Exemplo de saída:

```text
2026-12-15T16:30:45.123
```

O resultado contém ano, mês, dia, hora, minuto, segundo e nanossegundo.

### Utilizando of()

O método `of()` permite definir manualmente uma data e um horário:

```java
LocalDateTime data = LocalDateTime.of(
    2026, 12, 15,
    14, 30, 0
);

System.out.println(data);
```

Também podemos utilizar um `LocalDate` e um `LocalTime`:

```java
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

LocalDate data = LocalDate.of(2026, 12, 15);
LocalTime horario = LocalTime.of(14, 30);

LocalDateTime dataHora = LocalDateTime.of(data, horario);
```

## 2. Obtendo informações da data e do horário

Podemos utilizar métodos para obter partes específicas de um `LocalDateTime`.

```java
LocalDateTime agora = LocalDateTime.now();

System.out.println(agora.getYear());
System.out.println(agora.getMonth());
System.out.println(agora.getMonthValue());
System.out.println(agora.getDayOfMonth());

System.out.println(agora.getHour());
System.out.println(agora.getMinute());
System.out.println(agora.getSecond());
System.out.println(agora.getNano());
```

| Método | Retorno |
|---|---|
| `getYear()` | Ano |
| `getMonth()` | Mês representado por `Month` |
| `getMonthValue()` | Mês em número |
| `getDayOfMonth()` | Dia do mês |
| `getDayOfWeek()` | Dia da semana |
| `getDayOfYear()` | Dia do ano |
| `getHour()` | Hora |
| `getMinute()` | Minuto |
| `getSecond()` | Segundo |
| `getNano()` | Nanossegundo |

## 3. Adicionando e removendo tempo

Assim como `LocalDate` e `LocalTime`, `LocalDateTime` possui métodos para adicionar ou subtrair períodos.

```java
LocalDateTime agora = LocalDateTime.now();

LocalDateTime amanha = agora.plusDays(1);
LocalDateTime semanaQueVem = agora.plusWeeks(1);
LocalDateTime proximoMes = agora.plusMonths(1);
LocalDateTime proximoAno = agora.plusYears(1);

LocalDateTime umaHoraAtras = agora.minusHours(1);
LocalDateTime dezMinutosAtras = agora.minusMinutes(10);
```

Também podemos trabalhar com segundos e nanossegundos:

```java
LocalDateTime futuro = agora.plusSeconds(30);
LocalDateTime passado = agora.minusNanos(500);
```

Esses métodos não modificam o objeto original. Eles retornam um novo `LocalDateTime`.

## 4. Comparando datas e horários

Podemos comparar dois objetos `LocalDateTime` utilizando métodos específicos.

```java
LocalDateTime data1 = LocalDateTime.of(2026, 12, 15, 10, 30);
LocalDateTime data2 = LocalDateTime.of(2026, 12, 15, 14, 30);

System.out.println(data1.isBefore(data2)); // true
System.out.println(data1.isAfter(data2));  // false
System.out.println(data1.isEqual(data2));  // false
```

| Método | Funcionamento |
|---|---|
| `isBefore()` | Verifica se uma data e horário são anteriores a outro. |
| `isAfter()` | Verifica se são posteriores. |
| `isEqual()` | Verifica se representam o mesmo instante na linha do tempo local. |
| `equals()` | Verifica se os valores dos objetos são iguais. |
| `compareTo()` | Compara os objetos, retornando um valor negativo, zero ou positivo. |

Exemplo utilizando `compareTo()`:

```java
int resultado = data1.compareTo(data2);

if (resultado < 0) {
    System.out.println("A primeira data é anterior.");
} else if (resultado > 0) {
    System.out.println("A primeira data é posterior.");
} else {
    System.out.println("As datas são iguais.");
}
```

## 5. Modificando partes específicas

Podemos alterar uma parte específica da data ou do horário utilizando métodos `with()`.

```java
LocalDateTime agora = LocalDateTime.now();

LocalDateTime novoAno = agora.withYear(2030);
LocalDateTime novoMes = agora.withMonth(5);
LocalDateTime novoDia = agora.withDayOfMonth(20);

LocalDateTime novaHora = agora.withHour(18);
LocalDateTime novoMinuto = agora.withMinute(45);
```

Esses métodos também retornam novos objetos, preservando o original.

## 6. Formatando LocalDateTime com DateTimeFormatter

Por padrão, `LocalDateTime` utiliza o formato ISO-8601, que apresenta a data e o horário separados pela letra `T`.

Para personalizar a exibição, podemos utilizar `DateTimeFormatter`.

```java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

LocalDateTime agora = LocalDateTime.now();

DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

String dataFormatada = agora.format(formato);

System.out.println(dataFormatada);
```

Exemplo de saída:

```text
15/12/2026 16:30:45
```

Alguns padrões importantes:

| Padrão | Significado |
|---|---|
| `dd` | Dia |
| `MM` | Mês |
| `yyyy` | Ano |
| `HH` | Hora no formato 24 horas |
| `hh` | Hora no formato 12 horas |
| `mm` | Minutos |
| `ss` | Segundos |
| `a` | Indicador AM/PM |

**Atenção:** `MM` representa mês, enquanto `mm` representa minutos.

## 7. Convertendo entre LocalDateTime, LocalDate e LocalTime

Como `LocalDateTime` combina data e horário, podemos extrair cada parte separadamente.

```java
LocalDateTime dataHora = LocalDateTime.now();

LocalDate data = dataHora.toLocalDate();
LocalTime horario = dataHora.toLocalTime();
```

Também podemos combinar um `LocalDate` com um `LocalTime`:

```java
LocalDate data = LocalDate.now();
LocalTime horario = LocalTime.now();

LocalDateTime dataHora = LocalDateTime.of(data, horario);
```

## 8. Calculando períodos com Period e Duration

Podemos utilizar `Period` para calcular diferenças relacionadas a anos, meses e dias.

```java
import java.time.LocalDateTime;
import java.time.Period;

LocalDateTime inicio = LocalDateTime.of(2026, 1, 1, 10, 0);
LocalDateTime fim = LocalDateTime.of(2026, 3, 15, 10, 0);

Period periodo = Period.between(inicio.toLocalDate(), fim.toLocalDate());

System.out.println(periodo.getMonths());
System.out.println(periodo.getDays());
```

Já `Duration` é utilizada para calcular diferenças baseadas em tempo, como horas, minutos e segundos.

```java
import java.time.Duration;
import java.time.LocalDateTime;

LocalDateTime inicio = LocalDateTime.of(2026, 12, 15, 10, 0);
LocalDateTime fim = LocalDateTime.of(2026, 12, 15, 12, 30);

Duration duracao = Duration.between(inicio, fim);

System.out.println(duracao.toHours());
System.out.println(duracao.toMinutes());
```

Nesse exemplo, a duração corresponde a 2 horas e 30 minutos.

## 9. Diferença entre LocalDate, LocalTime e LocalDateTime

| Classe | Representa | Exemplo |
|---|---|---|
| `LocalDate` | Apenas uma data | 15/12/2026 |
| `LocalTime` | Apenas um horário | 14:30:00 |
| `LocalDateTime` | Data e horário juntos | 15/12/2026 14:30:00 |

## 10. Observações importantes

- `LocalDateTime` é imutável: seus métodos retornam novos objetos.
- Não armazena fuso horário nem offset UTC.
- Não deve ser utilizado sozinho quando precisamos representar um instante global exato, como o horário de uma transação em diferentes países.
- Para situações que exigem fuso horário, podemos utilizar `ZonedDateTime` ou `OffsetDateTime`.
- Faz parte da API moderna `java.time`, introduzida no Java 8.

## Conclusão

A classe `LocalDateTime` é utilizada quando precisamos trabalhar com datas e horários simultaneamente, sem considerar informações de fuso horário.

Ela reúne funcionalidades de `LocalDate` e `LocalTime`, permitindo criar, comparar, modificar, formatar e calcular diferenças entre datas e horários de maneira simples e organizada.


## 📅 Dia 55

# Instant no Java

A classe `Instant`, do pacote `java.time`, representa um instante específico na linha do tempo, utilizando como referência o **Unix Epoch**.

O Unix Epoch corresponde a `01/01/1970 às 00:00:00 UTC`.

Diferentemente de `LocalDate`, `LocalTime` e `LocalDateTime`, que representam datas e horários locais sem informações de fuso, `Instant` representa um ponto global no tempo, baseado em UTC.

É bastante utilizado em situações como:

- Registrar quando um usuário realizou uma ação.
- Armazenar o momento de criação de um registro.
- Registrar logs de sistemas.
- Medir intervalos de execução.
- Trabalhar com horários entre diferentes países.

## 1. Criando um Instant

Para utilizar a classe, precisamos importá-la:

```java
import java.time.Instant;
```

### Utilizando now()

O método `now()` retorna o instante atual do relógio do sistema:

```java
Instant agora = Instant.now();

System.out.println(agora);
```

Exemplo de saída:

```text
2026-12-15T19:30:45.123Z
```

Observe o `Z` no final. Ele indica que o horário está representado em UTC.

### Utilizando parse()

Também podemos criar um `Instant` a partir de uma String no formato ISO-8601:

```java
Instant data = Instant.parse("2026-12-15T19:30:00Z");

System.out.println(data);
```

O método `parse()` interpreta a String e converte seu conteúdo para um objeto `Instant`.

## 2. Obtendo informações de um Instant

Podemos obter informações sobre o instante utilizando alguns métodos:

```java
Instant agora = Instant.now();

System.out.println(agora.getEpochSecond());
System.out.println(agora.getNano());
System.out.println(agora.toEpochMilli());
```

| Método | Funcionamento |
|---|---|
| `getEpochSecond()` | Retorna os segundos desde o Unix Epoch. |
| `getNano()` | Retorna a parte fracionária em nanossegundos. |
| `toEpochMilli()` | Retorna o instante convertido para milissegundos desde o Unix Epoch. |

### Entendendo Epoch

O Epoch é uma referência utilizada para representar o tempo numericamente.

Por exemplo:

```java
Instant instante = Instant.ofEpochSecond(0);

System.out.println(instante);
```

Saída:

```text
1970-01-01T00:00:00Z
```

Como o valor é zero, estamos exatamente no início do Unix Epoch.

## 3. Criando Instant a partir de segundos e milissegundos

Podemos criar instantes utilizando valores numéricos.

### ofEpochSecond()

Recebe a quantidade de segundos desde o Unix Epoch:

```java
Instant instante = Instant.ofEpochSecond(1000);

System.out.println(instante);
```

Nesse caso, estamos representando um instante 1.000 segundos depois do início do Epoch.

### ofEpochMilli()

Recebe a quantidade de milissegundos desde o Unix Epoch:

```java
Instant instante = Instant.ofEpochMilli(1000);

System.out.println(instante);
```

Como 1.000 milissegundos equivalem a 1 segundo, o resultado representa um segundo depois do Epoch.

## 4. Adicionando e removendo tempo

Assim como outras classes da API `java.time`, `Instant` possui métodos para adicionar e subtrair unidades de tempo.

```java
Instant agora = Instant.now();

Instant futuro = agora.plusSeconds(60);
Instant passado = agora.minusSeconds(60);

Instant proximoMinuto = agora.plusMillis(1000);
Instant proximoPeriodo = agora.plusNanos(500);
```

Também podemos trabalhar com minutos, horas e dias:

```java
Instant daquiUmaHora = agora.plus(1, ChronoUnit.HOURS);
Instant ontem = agora.minus(1, ChronoUnit.DAYS);
```

Para utilizar `ChronoUnit`, precisamos importar:

```java
import java.time.temporal.ChronoUnit;
```

Esses métodos retornam novos objetos, pois `Instant` é imutável.

## 5. Comparando instantes

Podemos comparar dois objetos `Instant` para descobrir qual aconteceu primeiro.

```java
Instant instante1 = Instant.parse("2026-12-15T10:00:00Z");
Instant instante2 = Instant.parse("2026-12-15T12:00:00Z");

System.out.println(instante1.isBefore(instante2)); // true
System.out.println(instante1.isAfter(instante2));  // false
System.out.println(instante1.equals(instante2));   // false
```

| Método | Funcionamento |
|---|---|
| `isBefore()` | Verifica se um instante aconteceu antes de outro. |
| `isAfter()` | Verifica se aconteceu depois. |
| `equals()` | Verifica se os valores dos instantes são iguais. |
| `compareTo()` | Compara dois instantes, retornando um valor negativo, zero ou positivo. |

## 6. Calculando diferenças com Duration

A classe `Duration` pode ser utilizada em conjunto com `Instant` para calcular o intervalo entre dois instantes.

```java
import java.time.Instant;
import java.time.Duration;

Instant inicio = Instant.now();

// Simulando uma operação
Instant fim = inicio.plusSeconds(120);

Duration duracao = Duration.between(inicio, fim);

System.out.println(duracao.toSeconds());
System.out.println(duracao.toMinutes());
```

Saída:

```text
120
2
```

Isso é útil para medir intervalos de tempo entre acontecimentos.

### Exemplo prático: medindo o tempo de execução

Podemos utilizar `Instant` para registrar o início e o término de uma operação:

```java
Instant inicio = Instant.now();

// Operação que queremos medir
for (int i = 0; i < 1000000; i++) {
    Math.sqrt(i);
}

Instant fim = Instant.now();

Duration duracao = Duration.between(inicio, fim);

System.out.println("Tempo decorrido: " + duracao.toMillis() + " ms");
```

Esse exemplo calcula o intervalo entre dois instantes. Para medições de desempenho mais precisas, especialmente de operações muito rápidas, a classe `System.nanoTime()` é mais apropriada.

## 7. Convertendo Instant para outras classes

Podemos converter um `Instant` para outras classes da API `java.time`.

### Instant para LocalDateTime

Para realizar essa conversão, precisamos informar o fuso horário desejado:

```java
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

Instant agora = Instant.now();

LocalDateTime dataHora = LocalDateTime.ofInstant(
    agora,
    ZoneId.systemDefault()
);

System.out.println(dataHora);
```

O `ZoneId.systemDefault()` utiliza o fuso horário configurado no sistema.

### Instant para ZonedDateTime

Também podemos converter diretamente para `ZonedDateTime`:

```java
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.ZoneId;

Instant agora = Instant.now();

ZonedDateTime dataHora = agora.atZone(
    ZoneId.of("America/Sao_Paulo")
);

System.out.println(dataHora);
```

Nesse caso, o instante é apresentado utilizando o fuso horário de São Paulo.

## 8. Diferença entre Instant e LocalDateTime

Embora as duas classes representem informações relacionadas ao tempo, elas possuem finalidades diferentes.

| Classe | Representação | Fuso horário |
|---|---|---|
| `Instant` | Ponto específico na linha do tempo | UTC |
| `LocalDateTime` | Data e horário locais | Não possui |
| `ZonedDateTime` | Data e horário associados a uma região | Possui |

Exemplo:

```java
Instant instante = Instant.now();

LocalDateTime local = LocalDateTime.ofInstant(
    instante,
    ZoneId.of("America/Sao_Paulo")
);
```

O `Instant` representa o mesmo momento global independentemente do país. Já o `LocalDateTime` apresenta esse momento de acordo com o horário local escolhido.

## 9. Observações importantes

- `Instant` é imutável.
- Seu ponto de referência é o Unix Epoch.
- Trabalha com UTC, não armazenando o fuso horário de uma região.
- Possui precisão de nanossegundos na representação.
- É indicado para registrar acontecimentos que precisam ser comparados globalmente.
- Para apresentar uma data e horário de acordo com uma região, podemos utilizar `ZonedDateTime`.
- Faz parte da API moderna `java.time`, introduzida no Java 8.

## Conclusão

A classe `Instant` é utilizada para representar um ponto específico na linha do tempo, independentemente do fuso horário local.

Ela é especialmente útil para logs, registros de eventos, armazenamento de datas e horários e comparação de acontecimentos em sistemas distribuídos.

Enquanto `LocalDateTime` representa uma data e horário sem fuso, `Instant` representa um momento global baseado no UTC.



## 📅 Dia 55

## 📅 Period no Java

A classe `Period`, pertencente ao pacote `java.time`, é utilizada para representar um período de tempo entre duas datas, trabalhando com **anos, meses e dias**.

Ela é especialmente útil quando precisamos calcular intervalos entre datas, como idade, tempo de experiência, duração de contratos ou quantidade de dias entre dois eventos.

### 🔹 Importação

Para utilizar a classe `Period`, é necessário importar:

```java
import java.time.Period;
import java.time.LocalDate;
```

### 🔹 Criando um Period

Podemos criar um período utilizando o método `of()`, informando a quantidade de anos, meses e dias:

```java
Period periodo = Period.of(2, 5, 10);
```

Nesse exemplo, temos:
- `2`: anos.
- `5`: meses.
- `10`: dias.

Ou seja, o período representa 2 anos, 5 meses e 10 dias.

### 🔹 Calculando a diferença entre duas datas

Um dos principais usos do `Period` é calcular a diferença entre duas datas utilizando o método `between()`:

```java
LocalDate dataInicial = LocalDate.of(2020, 5, 10);
LocalDate dataFinal = LocalDate.of(2025, 8, 20);

Period diferenca = Period.between(dataInicial, dataFinal);

System.out.println(diferenca.getYears() + " anos");
System.out.println(diferenca.getMonths() + " meses");
System.out.println(diferenca.getDays() + " dias");
```

**Resultado:**

```text
5 anos
3 meses
10 dias
```

Nesse caso, o Java calcula automaticamente a diferença entre as duas datas e retorna o intervalo em anos, meses e dias.

### 🔹 Métodos importantes

| Método | Descrição |
|---|---|
| `Period.of(anos, meses, dias)` | Cria um período manualmente. |
| `Period.between(data1, data2)` | Calcula a diferença entre duas datas. |
| `getYears()` | Retorna a quantidade de anos. |
| `getMonths()` | Retorna a quantidade de meses. |
| `getDays()` | Retorna a quantidade de dias. |
| `isZero()` | Verifica se o período é zero. |
| `isNegative()` | Verifica se o período é negativo. |
| `plusDays()` | Adiciona dias ao período. |
| `minusDays()` | Subtrai dias do período. |
| `getDays()` | Retorna o componente de dias do período. |

### 🔹 Diferença entre Period e Duration

Embora as duas classes trabalhem com intervalos de tempo, existe uma diferença importante:

- **Period:** trabalha com anos, meses e dias, sendo utilizado principalmente com datas (`LocalDate`).
- **Duration:** trabalha com horas, minutos, segundos e nanossegundos, sendo utilizado principalmente com horários e instantes (`LocalTime`, `LocalDateTime` e `Instant`).

### 💡 Resumindo

A classe `Period` facilita os cálculos entre datas no Java, permitindo descobrir quanto tempo existe entre dois dias em termos de anos, meses e dias, sem precisar realizar esses cálculos manualmente.




## 📅 Dia 56

## ⏱️ ChronoUnit em Java

`ChronoUnit` é um `enum` do pacote `java.time.temporal` (disponível desde o Java 8) que representa unidades de tempo, como dias, meses e anos. Ele é usado principalmente para **calcular a diferença entre datas** e para **somar ou subtrair períodos**.

### Unidades mais usadas

| Tipo | Unidades |
|---|---|
| Tempo | `NANOS`, `MILLIS`, `SECONDS`, `MINUTES`, `HOURS` |
| Data | `DAYS`, `WEEKS`, `MONTHS`, `YEARS`, `DECADES`, `CENTURIES` |

### Exemplos

```java
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ExemploChronoUnit {
    public static void main(String[] args) {
        LocalDate inicio = LocalDate.of(2026, 1, 1);
        LocalDate fim = LocalDate.of(2026, 12, 25);

        // Diferença entre duas datas
        long dias = ChronoUnit.DAYS.between(inicio, fim);     // 358
        long meses = ChronoUnit.MONTHS.between(inicio, fim);  // 11

        // Somar e subtrair
        LocalDate proximaSemana = inicio.plus(1, ChronoUnit.WEEKS);   // 2026-01-08
        LocalDate mesAnterior = inicio.minus(1, ChronoUnit.MONTHS);   // 2025-12-01

        // Zerar as unidades menores que a hora
        LocalDateTime dataHora = LocalDateTime.of(2026, 1, 1, 14, 35, 20);
        LocalDateTime horaCheia = dataHora.truncatedTo(ChronoUnit.HOURS); // 2026-01-01T14:00
    }
}
```

### Pontos de atenção

- `between` retorna um `long` contando apenas **unidades completas**. De 01/01 até 25/12 são 11 meses, mesmo faltando pouco para 12.
- Se a data final for anterior à inicial, o resultado é **negativo**.
- Nem todo tipo aceita todas as unidades. Usar `ChronoUnit.HOURS` com um `LocalDate`, que não tem horário, lança `UnsupportedTemporalTypeException`.
