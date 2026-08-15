package com.example.bookswapapp.activities;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookswapapp.R;

public class QAActivity extends AppCompatActivity {

    private LinearLayout llQAContainer;
    private Handler handler = new Handler();

    private String[][] qaList = {
            {"How can I donate a book?", "You can go to the Donate section and fill in details. 📚"},
            {"Is donating free?", "Yes! 100% free. 🙌"},
            {"Can I donate used books?", "Yes, as long as they are in good condition. ✅"},
            {"What happens after I donate?", "We distribute the books to children from poor backgrounds. ❤️"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qa);

        llQAContainer = findViewById(R.id.llQAContainer);

        for (String[] qa : qaList) {
            addQAItem(qa[0], qa[1]);
        }
    }

    private void addQAItem(String question, String answer) {
        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.VERTICAL);
        itemLayout.setPadding(24, 16, 24, 16);
        itemLayout.setBackgroundColor(0xFFE0F7FA); // soft background for each Q&A
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 24);
        itemLayout.setLayoutParams(params);

        TextView tvQuestion = new TextView(this);
        tvQuestion.setText("Q: " + question);
        tvQuestion.setTextSize(18);
        tvQuestion.setTypeface(null, android.graphics.Typeface.BOLD);
        tvQuestion.setTextColor(0xFF00796B); // dark teal
        tvQuestion.setPadding(0, 0, 0, 8);

        TextView tvAnswer = new TextView(this);
        tvAnswer.setText("");
        tvAnswer.setTextSize(16);
        tvAnswer.setTextColor(0xFF004D40); // darker teal
        tvAnswer.setVisibility(View.GONE);

        tvQuestion.setOnClickListener(v -> {
            if (tvAnswer.getVisibility() == View.GONE) {
                tvAnswer.setVisibility(View.VISIBLE);
                fadeIn(tvAnswer);
                tvAnswer.setText(""); // reset before typing
                typeAnswer(tvAnswer, answer, 0);
            } else {
                tvAnswer.setVisibility(View.GONE);
            }
        });

        itemLayout.addView(tvQuestion);
        itemLayout.addView(tvAnswer);

        llQAContainer.addView(itemLayout);
    }

    private void typeAnswer(TextView tv, String text, int index) {
        if (index < text.length()) {
            tv.append(String.valueOf(text.charAt(index)));
            handler.postDelayed(() -> typeAnswer(tv, text, index + 1), 50);
        }
    }

    private void fadeIn(View view) {
        AlphaAnimation anim = new AlphaAnimation(0f, 1f);
        anim.setDuration(300);
        view.startAnimation(anim);
    }
}
