# راه‌اندازی NEXORA با گوشی و GitHub

## ۱) فایل‌ها
محتوای این ZIP را در ریشه ریپوی `NEXORA-Messenger` قرار بده و فایل‌های هم‌نام را جایگزین کن. پوشه‌های پروژه باید مستقیماً در ریشه باشند؛ نه داخل یک پوشه اضافی.

## ۲) تنظیم امن کلیدهای Supabase در GitHub
در ریپوی GitHub برو به:
Settings → Secrets and variables → Actions → New repository secret

دو Secret با این نام‌ها بساز:

- `SUPABASE_URL` = آدرس اصلی پروژه، بدون `/rest/v1/`
- `SUPABASE_PUBLISHABLE_KEY` = کلید Publishable پروژه

کلید Publishable برای اپ کلاینت است. هرگز `service_role` یا `secret` key را در اپ یا GitHub قرار نده.

## ۳) ساخت APK
بعد از Commit کردن فایل‌ها، در GitHub برو به Actions و workflow با نام **Build NEXORA Android APK** را باز کن. پس از اجرای موفق، از بخش Artifacts فایل `NEXORA-debug-apk` را دریافت کن.

## ۴) تنظیمات Supabase Auth
در Supabase → Authentication → Providers مطمئن شو Email فعال است. اگر Confirm email فعال باشد، کاربر باید ایمیلش را تأیید کند. برای امنیت، تأیید ایمیل را بی‌دلیل خاموش نکن.

## وضعیت این نسخه
این نسخه اتصال واقعی ثبت‌نام و ورود با ایمیل و رمز عبور را پیاده می‌کند. هنوز فهرست مخاطبین، گفت‌وگوی خصوصی/گروهی، ارسال زنده پیام، اعلان‌ها، آپلود رسانه و رمزنگاری سرتاسری ساخته نشده‌اند. این APK نسخه آزمایشی است و پیش از انتشار عمومی باید تست امنیتی و کارکردی شود.
