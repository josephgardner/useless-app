package com.uselessapp;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.media.ToneGenerator;
import android.media.AudioManager;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.text.*;
import java.util.*;

public class MainActivity extends Activity {
    private LinearLayout root;
    private SharedPreferences prefs;
    private final Random random = new Random();
    private ToneGenerator tones;
    private static final int PINK = Color.rgb(242, 61, 115);
    private static final int PURPLE = Color.rgb(104, 65, 214);
    private static final int BLUE = Color.rgb(35, 130, 232);
    private static final int ORANGE = Color.rgb(244, 126, 37);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("useless_progress", MODE_PRIVATE);
        tones = new ToneGenerator(AudioManager.STREAM_MUSIC, 85);
        showMenu();
    }
    @Override public void onBackPressed() { showMenu(); }
    @Override protected void onDestroy() { tones.release(); super.onDestroy(); }

    private void base(String color) {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(dp(22),dp(24),dp(22),dp(20));
        root.setBackgroundColor(Color.parseColor(color)); setContentView(root);
    }
    private TextView text(String value, float size) { TextView v=new TextView(this); v.setText(value); v.setTextSize(size); v.setTextColor(Color.rgb(38,32,48)); v.setPadding(0,dp(7),0,dp(7)); return v; }
    private Button button(String label) { return arcadeButton(label, PINK); }
    private Button arcadeButton(String label, int color) { Button b=new Button(this); b.setText(label); b.setTextSize(18); b.setAllCaps(false); b.setTextColor(Color.WHITE); b.setTypeface(Typeface.DEFAULT_BOLD); b.setElevation(dp(5)); b.setBackground(round(color, 22)); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(62)); p.setMargins(0,dp(8),0,dp(8)); root.addView(b,p); return b; }
    private GradientDrawable round(int color, int radius) { GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); d.setStroke(dp(3),Color.argb(85,35,20,70)); return d; }
    private int dp(int v) { return (int)(v*getResources().getDisplayMetrics().density); }
    private void title(String t, String sub) { TextView h=text(t,32); h.setTypeface(Typeface.DEFAULT_BOLD); h.setLetterSpacing(.03f); root.addView(h); TextView s=text(sub,16); s.setTypeface(Typeface.create(Typeface.SANS_SERIF,Typeface.BOLD)); root.addView(s); }
    private Button back() { Button b=button("← Back to pointless choices"); b.setTextSize(14); return b; }

    private void showMenu() {
        base("#FFF4C9"); title("THE USELESS APP", "Tiny arcade games. Giant nonsense.");
        TextView mascot=text("🤖  CAPTAIN NONSENSE: READY FOR ABSOLUTELY NOTHING!",15); mascot.setGravity(Gravity.CENTER); mascot.setTypeface(Typeface.DEFAULT_BOLD); mascot.setTextColor(Color.WHITE); mascot.setBackground(round(PURPLE,18)); mascot.setPadding(dp(10),dp(10),dp(10),dp(10)); root.addView(mascot);
        String[] nonsense={"TODAY'S NONSENSE: Tap buttons. Feel powerful.","TODAY'S NONSENSE: Cats are currently winning.","TODAY'S NONSENSE: 0 chores completed. Excellent.","TODAY'S NONSENSE: A button misses you.","TODAY'S NONSENSE: Your score means nothing. Keep going!"};
        Calendar now=Calendar.getInstance(); TextView daily=text(nonsense[now.get(Calendar.DAY_OF_YEAR)%nonsense.length],14); daily.setGravity(Gravity.CENTER); daily.setTypeface(Typeface.DEFAULT_BOLD); root.addView(daily);
        Space s=new Space(this); root.addView(s,new LinearLayout.LayoutParams(1,0,1));
        Button typing=arcadeButton("⌨  TYPING SOUNDS", BLUE); typing.setOnClickListener(v->showTyping());
        Button big=arcadeButton("🔴  BIG BUTTON", PINK); big.setOnClickListener(v->showBigButton());
        Button cats=arcadeButton("🐱  CAT CLICKER", ORANGE); cats.setOnClickListener(v->showCats());
        Button achievements=arcadeButton("🏆  ACHIEVEMENTS", PURPLE); achievements.setOnClickListener(v->showAchievements());
        TextView footer=text("Progress is saved. Your dignity is not.",13); footer.setGravity(Gravity.CENTER); root.addView(footer);
    }

    private void showTyping() {
        base("#E3F6FF"); title("Typing Sounds", "Every key makes a different, deeply important noise.");
        EditText input=new EditText(this); input.setTextSize(25); input.setHint("Type literally anything..."); input.setSingleLine(false); input.setBackground(round(Color.WHITE,18)); input.setPadding(dp(16),dp(16),dp(16),dp(16));
        root.addView(input,new LinearLayout.LayoutParams(-1,dp(150)));
        TextView ripple=text("TYPE TO MAKE A RIPPLE!",23); ripple.setGravity(Gravity.CENTER); ripple.setTypeface(Typeface.DEFAULT_BOLD); ripple.setTextColor(BLUE); root.addView(ripple);
        TextView note=text("0 very meaningful noises",16); note.setGravity(Gravity.CENTER); root.addView(note);
        input.addTextChangedListener(new TextWatcher() { int before; public void beforeTextChanged(CharSequence s,int st,int c,int a){before=s.length();} public void onTextChanged(CharSequence s,int st,int beforeCount,int count){ if(count>0){ beep(); String[] pops={"POP!", "BLOOP!", "ZING!", "KAPOW!", "BEEP!"}; ripple.setText(pops[random.nextInt(pops.length)]+"  ◌  "+pops[random.nextInt(pops.length)]); ripple.setTextColor(new int[]{BLUE,PINK,PURPLE,ORANGE}[random.nextInt(4)]); ripple.setScaleX(.8f);ripple.setScaleY(.8f);ripple.animate().scaleX(1.12f).scaleY(1.12f).setDuration(90).withEndAction(()->ripple.animate().scaleX(1).scaleY(1).setDuration(110)).start(); note.setText(s.length()+" very meaningful noises"); String word=s.toString().trim(); if(word.matches("[A-Za-z]{2,}")){ unlock("typed"); } } } public void afterTextChanged(Editable e){} });
        Button b=back(); b.setOnClickListener(v->showMenu()); input.requestFocus(); input.postDelayed(()->((InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).showSoftInput(input,InputMethodManager.SHOW_IMPLICIT),200);
    }
    private void beep() { int[] toneset={ToneGenerator.TONE_PROP_BEEP,ToneGenerator.TONE_PROP_ACK,ToneGenerator.TONE_DTMF_1,ToneGenerator.TONE_DTMF_5,ToneGenerator.TONE_SUP_RADIO_ACK}; tones.startTone(toneset[random.nextInt(toneset.length)], 100); }

    private void showBigButton() {
        base("#FFE0ED"); title("The Big Button", "Pressing it changes everything. Except nothing.");
        TextView count=text("Presses: "+prefs.getInt("presses",0),22); count.setGravity(Gravity.CENTER); root.addView(count);
        TextView time=text(prefs.getBoolean("hundred",false)?"100 presses took "+format(prefs.getLong("hundred_time",0)):"Keep going. A dubious reward waits at 100.",15); time.setGravity(Gravity.CENTER); root.addView(time);
        TextView reaction=text("THE BUTTON IS WATCHING.",20); reaction.setTypeface(Typeface.DEFAULT_BOLD); reaction.setTextColor(PINK); reaction.setGravity(Gravity.CENTER); root.addView(reaction);
        Space spacer=new Space(this); root.addView(spacer,new LinearLayout.LayoutParams(1,0,1));
        Button big=new Button(this); big.setText("PRESS\nME"); big.setTextSize(38); big.setTextColor(Color.WHITE); big.setTypeface(Typeface.DEFAULT_BOLD); big.setAllCaps(false); big.setBackground(round(Color.RED,100)); root.addView(big,new LinearLayout.LayoutParams(-1,dp(240)));
        final long[] started={prefs.getLong("button_started",0)};
        big.setOnClickListener(v->{ if(started[0]==0){started[0]=System.currentTimeMillis(); prefs.edit().putLong("button_started",started[0]).apply();} int p=prefs.getInt("presses",0)+1; prefs.edit().putInt("presses",p).apply(); count.setText("Presses: "+p); String[] teases={"NICE. STILL USELESS.","THE BUTTON APPROVES.","WOW. ANOTHER ONE.","THIS IS YOUR LEGACY.","ABSOLUTELY ICONIC."}; reaction.setText(teases[random.nextInt(teases.length)]); reaction.setRotation(random.nextInt(15)-7); int c=Color.rgb(80+random.nextInt(160),50+random.nextInt(170),50+random.nextInt(170)); big.setBackground(round(c,100)); root.setBackgroundColor(Color.rgb(180+random.nextInt(70),180+random.nextInt(70),180+random.nextInt(70))); big.animate().scaleX(.94f).scaleY(.94f).setDuration(55).withEndAction(()->big.animate().scaleX(1).scaleY(1).setDuration(90)).start(); beep(); if(p>=100&&!prefs.getBoolean("hundred",false)){ long elapsed=System.currentTimeMillis()-started[0]; prefs.edit().putBoolean("hundred",true).putLong("hundred_time",elapsed).apply(); unlock("hundred"); time.setText("Achievement unlocked! You wasted "+format(elapsed)+"."); } });
        Space low=new Space(this); root.addView(low,new LinearLayout.LayoutParams(1,0,1)); Button b=back(); b.setOnClickListener(v->showMenu());
    }
    private String format(long millis){ long s=Math.max(0,millis/1000); return s<60?s+" seconds":(s/60)+" min "+(s%60)+" sec"; }

    private void showCats() {
        base("#DFF7E6"); title("Cat Clicker", "Cats: good. Dogs: accidentally devastating.");
        TextView score=text("Score: 0  •  Best: "+prefs.getInt("cat_best",0),22); score.setGravity(Gravity.CENTER); root.addView(score);
        CatBoard board=new CatBoard(this, score); root.addView(board,new LinearLayout.LayoutParams(-1,0,1)); Button b=back(); b.setOnClickListener(v->{board.stop();showMenu();});
    }
    private class CatBoard extends View {
        Paint p=new Paint(1); ArrayList<Creature> creatures=new ArrayList<>(); int score=0, catClicks=0; TextView label; Handler handler=new Handler(); boolean running=true; String shout=""; long shoutUntil=0;
        Runnable tick=new Runnable(){ public void run(){ if(!running)return; if(getWidth()>0){ if(creatures.size()<6+(catClicks/3)) addCreature(random.nextInt(5)==0&&catClicks>4); for(Creature c:creatures){c.x+=c.dx*(1+catClicks*.05f);c.y+=c.dy*(1+catClicks*.05f); if(c.x<0||c.x>getWidth()-dp(58))c.dx=-c.dx;if(c.y<0||c.y>getHeight()-dp(58))c.dy=-c.dy;} invalidate();} handler.postDelayed(this,30); }};
        CatBoard(Context c,TextView l){super(c);label=l;p.setTypeface(Typeface.DEFAULT_BOLD);setBackground(round(Color.WHITE,24));handler.post(tick);}
        void addCreature(boolean dog){ creatures.add(new Creature(dog,random.nextInt(Math.max(1,getWidth())),random.nextInt(Math.max(1,getHeight())),(random.nextFloat()*3+1)*(random.nextBoolean()?1:-1),(random.nextFloat()*3+1)*(random.nextBoolean()?1:-1))); }
        protected void onDraw(Canvas c){super.onDraw(c);p.setTextSize(dp(44));for(Creature a:creatures){p.setColor(a.dog?Color.rgb(160,100,55):Color.rgb(240,145,65));c.drawText(a.dog?"🐶":"🐱",a.x,a.y+dp(44),p);} if(System.currentTimeMillis()<shoutUntil){p.setTextSize(dp(28));p.setColor(PINK);p.setTextAlign(Paint.Align.CENTER);c.drawText(shout,getWidth()/2,dp(48),p);p.setTextAlign(Paint.Align.LEFT);}}
        public boolean onTouchEvent(android.view.MotionEvent e){if(e.getAction()!=1)return true; for(int i=creatures.size()-1;i>=0;i--){Creature a=creatures.get(i);if(e.getX()>=a.x&&e.getX()<a.x+dp(60)&&e.getY()>=a.y&&e.getY()<a.y+dp(60)){score+=a.dog?-1:1;if(!a.dog)catClicks++;shout=a.dog?"DOG! -1!":"MEOW! +1!";shoutUntil=System.currentTimeMillis()+550;creatures.remove(i); int best=Math.max(prefs.getInt("cat_best",0),score);prefs.edit().putInt("cat_best",best).apply();label.setText("Score: "+score+"  •  Best: "+best+(catClicks>8?"  •  CHAOS!":""));beep();if(score>=50)unlock("cats");return true;}}return true;}
        void stop(){running=false;handler.removeCallbacks(tick);} }
    private class Creature {boolean dog;float x,y,dx,dy;Creature(boolean d,float x,float y,float dx,float dy){dog=d;this.x=x;this.y=y;this.dx=dx;this.dy=dy;}}

    private void showAchievements() {
        base("#F3E8FF"); title("Achievements", "Evidence that your time went somewhere.");
        achievement("You Actually Typed Something Useful", "Type a real word in Typing Sounds.",prefs.getBoolean("typed",false),"");
        achievement("You Just Wasted Your Time", "Press the Big Button 100 times.",prefs.getBoolean("hundred",false),prefs.getInt("presses",0)+" / 100 presses");
        achievement("How Did You Click All the Cats?", "Reach 50 points in Cat Clicker.",prefs.getBoolean("cats",false),prefs.getInt("cat_best",0)+" / 50 best score");
        Space s=new Space(this);root.addView(s,new LinearLayout.LayoutParams(1,0,1)); Button b=back();b.setOnClickListener(v->showMenu());
    }
    private void achievement(String name,String description,boolean unlocked,String progress){ TextView v=text((unlocked?"🏆 ":"🔒 ")+name+"\n"+description+(progress.isEmpty()?"":"\n"+progress),18); v.setPadding(dp(14),dp(14),dp(14),dp(14));v.setBackground(round(unlocked?Color.rgb(255,224,103):Color.WHITE,18));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,dp(8),0,dp(8));root.addView(v,lp); }
    private void unlock(String key){ if(!prefs.getBoolean(key,false)){prefs.edit().putBoolean(key,true).apply(); celebrate();} }
    private void celebrate(){ TextView party=text("🎉  ACHIEVEMENT GET!  🎉\nYOU DID A VERY USELESS THING!",20); party.setGravity(Gravity.CENTER); party.setTypeface(Typeface.DEFAULT_BOLD); party.setTextColor(Color.WHITE); party.setBackground(round(PURPLE,22)); party.setPadding(dp(10),dp(12),dp(10),dp(12)); root.addView(party,0); party.setScaleX(.4f); party.setScaleY(.4f); party.animate().scaleX(1).scaleY(1).setDuration(260).start(); Toast.makeText(this,"Confetti! You unlocked an achievement!",Toast.LENGTH_LONG).show(); }
}
