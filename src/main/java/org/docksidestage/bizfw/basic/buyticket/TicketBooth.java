/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.bizfw.basic.buyticket;
import java.time.LocalTime;
import org.docksidestage.bizfw.basic.buyticket.Ticket.TicketType;

// #1on1: $どこまでコードの勉強をすればいいのか？AIが... (2026/12/02)
// $なんだかんだAIが出してきたものがそのまま100点だったことがない → 人間がチェック
// $人間がちゃんと実装方針がわかってないと、ちゃんとした実装をしてくれない。
// 80点なのか？97点なのか？を人間が判定しないといけないので、80も97も人間に求められる能力変わらない。
// $3点だけ採点するってことができない。
// 100点分判定しないといけないので、なんだかんだ人間に求められる。
// 100点であっても人間が100点を判断しないといけない。
// 100点が10回続く、半年続くとかになった時初めて、人間が何も気にしなくなる。
// $AIレビューが書き方のレビューがあまり...
// 書き方は答えがないところだからあまり得意ではないかもしれない。
// $自分のチームは書き方が厳しい方。
// 素晴らしい。
// 
// まだAIが完璧でない以上は、人間が "完璧に" 管理をしてあげないといけない。
//
// AIコードの出したことを管理するためのコードの勉強、にモチベーションが湧くかどうか？
// (昔のSEの話と通じるところあるかも!?)
//
// コードそのものの知識はいつかは使わなくなると想像はする。
//
// 例えばjavatryでは、組み立て能力、デザインバランス能力などなど、
// プログラミングから一般開発能力、思考能力、分析能力が大いに学べるはず。
// (外でもできるけど)プログラミングはこういうものが学びやすい。
// 技能を身につけやすい。技能を学ぶのにコードの勉強つまりプログラミング。
// そう考えると、もうちょいモチベーション湧くかな？
//
// コードのためにコードの勉強をするのではなく、
// 自分の能力開発のためにコードの勉強をするって考え方になってもらえたら。
// 思考のコツを見つけて、自分のものにする体験をたくさん積んで、良い経験値にして欲しい。
//
// TODO hattori [読み物課題] 実装方法よりも機能概念を by jflute (2026/12/02)
// https://jflute.hatenadiary.jp/entry/20110531/1306825539
// 機能の問題領域にフォーカス。
//

// done hattori authorの追加をお願いします by jflute (2026/09/24)
/**
 * @author jflute
 * @author hattori
 */
public class TicketBooth {

    // ===================================================================================
    //                                                                          Definition
    //                                                                          ==========
    private static final int MAX_QUANTITY = 10;
    // #1on1: $twoDayのwhenのコメントは、一応気にした記憶がある (2026/10/13)
    // じゃあOK。
    // jfluteだと、"when 2019/06/15" まんまではなく、"↑と同じ" みたいに表現を変えたり。
    // コピペミスじゃないですよってのを示すために。

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private int quantity = MAX_QUANTITY;
    private Integer salesProceeds; // null allowed: until first purchase

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBooth() {
    }

    // ===================================================================================
    //                                                                          Buy Ticket
    //                                                                          ==========
    // you can rewrite comments for your own language by jflute
    // e.g. Japanese
    // /**
    // * 1Dayパスポートを買う、パークゲスト用のメソッド。
    // * @param handedMoney パークゲストから手渡しされたお金(金額) (NotNull, NotMinus)
    // * @throws TicketSoldOutException ブース内のチケットが売り切れだったら
    // * @throws TicketShortMoneyException 買うのに金額が足りなかったら
    // */
    // done hattori buyTicket()とsalesCalculation()の間に追加処理が入ったときに... by jflute (2026/09/24)
    // 呼び出し側の修正を一箇所で済ませられるようにしたい。
    // (あと例えば、buyTicket()とsalesCalculation()の順番を入れ替えるってときに一箇所修正で済むように)
    // done hattori @returnの追加をお願いします by jflute (2026/10/13)
    // e.g. @return 購入したチケット (NotNull)
    /**
     * Buy one-day passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @return The purchased one-day passport. (NotNull)
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     */
    public Ticket buyOneDayPassport(Integer handedMoney) {
        TicketBuyResult buyResult = buyPassport(handedMoney, TicketType.ONE_DAY);
        // #1on1: いいね、コメントアウトにコメントがあるのとてもGood (2026/10/30)
        // $コメントアウトだからといってコメント書いた意識じゃないかもだけど、
        // $残すからには何か書いておかないと思った。(or 行ごと消す)
        // $コメントアウトだけが残ってる状態が気持ち悪いと思った。
        // Lasta Di の例を出しみた。
        // https://github.com/lastaflute/lasta-di/commit/a653ea137c6d080d918056987e3f0340ff4476c5#diff-c810ed4c9ab6eb031e234fb2fae6e36aa4f485abaf6ec118e15c41e45bae8d77R67
        //        calculateChange(handedMoney, ONE_DAY_PRICE); //one-day passportのときはお釣りの計算は不要なのでコメントアウト
        return buyResult.getTicket();
    }

    public TicketBuyResult buyTwoDayPassport(Integer handedMoney) {
        // done hattori quantityとsalesがくっついていた方が業務的に直感的かなと by jflute (2026/10/30)
        // changeはresult作る処理に近しいのかなと。どのみちchangeの変数をスコープを短くしたい。
        // (順番変わっても動くにしても、流れとして自然な順番を数秒考える)
        // #1on1: $handedMoneyが所持金というニュアンスだったから減らした (2026/09/24)
        // $いま、handedMoneyがもらったお金というニュアンスで捉えたらお釣りは別の方がいい
        // done hattori "パークゲストから手渡しされたお金(金額)" と書かれているので、お釣り変数も用意しましょう by jflute (2026/09/24)
        return buyPassport(handedMoney, TicketType.TWO_DAY);
    }

    //hattori buyTwoDayPassportの汎用関数、Step05ClassTest.javaの既存の処理も全部置き換えるとjavatryがやりづらくなるかと思ったので、上は上で残しています　
    // #1on1: buyPassport() でまるごと再利用できている (2026/11/19)
    // 一方で、メソッドによるチケット種別方式、引数enumによるチケット種別方式、どっちがいい？
    // $そもそもTicketTypeを指定することベースで考えた。金額の指定の間違いとか。
    // メソッドの選択でチケットを選ぶのか？引数のenumでチケットを選ぶのか？ここは差がない。
    // 仮にBoothで売らないチケット種別があったとしたら、メソッドの選択だと限定できる。
    // ある種、チケット種別(enum)の種類をメソッドで隠蔽しているとも言える。
    // メソッドによるチケット種別方式は、引数enumによるチケット種別方式をラップしている感ある。
    // ラップの仕方はメソッドだけとは限らず、enum BoothPurchaseableTicketType とかも。
    // done hattori publicのbuyPassport()をメインにするとして、せめて、既存メソッドの実装再利用しましょう by jflute (2026/11/19)
    public TicketBuyResult buyPassport(Integer handedMoney, TicketType ticketType) {
        Ticket ticket = new Ticket(ticketType);
        if (quantity <= 0) {
            throw new TicketSoldOutException("Sold out");
        }
        if (handedMoney < ticket.getDisplayPrice()) {
            throw new TicketShortMoneyException("Short money: " + handedMoney);
        }
        reduceTicketQuantity();
        calculateSales(ticket.getDisplayPrice());
        int change = calculateChange(handedMoney, ticket.getDisplayPrice());
        TicketBuyResult ticketBuyResult = new TicketBuyResult(ticket, change);
        return ticketBuyResult;
    }

    // done hattori Quantityのメソッドと、Salesのメソッドを位置を近づけましょう by jflute (2026/11/19)
    // #1on1: れっきとした明示的な業務としてメソッド化しているのGood (2026/10/30)
    // 行数が少なくても業務表現ということでメソッド化するのは良い。
    // 実際に、ここがDBに変わったりRemoteAPIに変わったりする可能性があるので、
    // いま1行なのはたまたま1行なだけ、という感覚。
    private void reduceTicketQuantity() {
        --quantity;
    }

    // #1on1: $changeの計算自体、doBuyTicket()なのか？ (2026/10/13)
    // $元々のdoBuyTicket()のニュアンスが、売上も入れないくらいチケットに特化した処理なので...
    // doBuyTicket()が広い意味か？狭い意味か？
    // 広い意味だったらそもそも売上も入ってもいいかも。
    // 狭い意味だったら確かにお釣りは独立した方がいいかも。
    // ただ、狭い意味の場合、もう --quantity しかないので、
    // メソッド名の抽象度が紛らわしいので、reduceQuantity() とか抽象度を周りに合わせる方が良いかも。
    // もしくは、Ticketの発行(new)までdoBuyTicket()の中までやって、チケット処理感を出す。
    //  → その場合、doBuyTicket()よりも、issueTicket() とかでも良いかも。
    //
    // メソッドの粒度、処理の配置(どのメソッドに置くのか？) が可読性につながる。
    // done hattori ぜひ思うがままにリファクタリングを by jflute (2026/10/13)

    // done hattori 一応、オーソドックスには、メソッド名は動詞始まりの方が良いかなと by jflute (2026/09/24)
    // (あえてこういう名前にして何かしらの特徴を得るみたいなテクニックはあるけど、普通はしない)
    // done hattori 引数名、変数は先頭小文字で (上は直ってる) by jflute (2026/10/13)
    // 格言: 「一つ直したら、他にも似たところがないか探す習慣を」
    // (練習で手を抜いたら、本番でも手を抜いてしまう話)
    private void calculateSales(int price) {
        if (salesProceeds != null) { // second or more purchase
            salesProceeds = salesProceeds + price;
        } else { // first purchase
            salesProceeds = price;
        }
    }

    // done hattori Javaの慣習として、変数名は先頭小文字 Price → price by jflute (2026/09/24)
    // done hattori publicのbuyとprivateのbuyがかぶるのを避ける手法がある by jflute (2026/09/24)
    // コントローラー的なbuyと実処理のbuy, が補完の一覧で混ざって若干わかりにくいのを避けるために、
    // 実処理は例えば doBuyTicket() にするとか。
    // もちろん違う単語を使って区別することもあるが、業務的にしっくり来なければ、
    // doのようなprefixで区別するってことよくある。会話上も区別しやすい。
    private int calculateChange(Integer handedMoney, int price) {
        // #1on1: test_class_letsFix_ticketQuantityReduction() の方でじっくり議論メモあり (2026/09/24)
        // done hattori handedMoney(手渡し金額)という概念の変数が、お釣りに変わっている by jflute (2026/10/13)
        // 短い変数なのでまあ良いじゃん感もあるんですが、やはり1行単位で見ると、誤解を産むこともある。
        // (実際、もっとこのメソッドの中が複雑で、業務の流れをパッと把握することができないレベルの場合も想定して)
        // #1on1: calculateChange()を作る場合のメリットのお話 (2026/10/13)
        // 小さくてもれっきとしたビジネスロジックということで、お釣りの計算を見つけやすくなる。
        // (存在感の表現: step4の最後のprivateメソッド群みたいな感じで)
        int change = handedMoney - price;
        return change;
    }

    public static class TicketSoldOutException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketSoldOutException(String msg) {
            super(msg);
        }
    }

    public static class TicketShortMoneyException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketShortMoneyException(String msg) {
            super(msg);
        }
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getQuantity() {
        return quantity;
    }

    public Integer getSalesProceeds() {
        return salesProceeds;
    }
}
