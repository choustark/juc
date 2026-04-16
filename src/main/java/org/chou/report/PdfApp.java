//package org.chou.report;
//
//
//import com.lowagie.text.Font;
//import com.lowagie.text.pdf.BaseFont;
//import fr.opensagres.xdocreport.itext.extension.font.IFontProvider;
//import org.apache.poi.xwpf.converter.pdf.PdfConverter;
//import org.apache.poi.xwpf.converter.pdf.PdfOptions;
//import org.apache.poi.xwpf.usermodel.XWPFDocument;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
///**
// * @Author Chou
// * @Description TODO
// * @ClassName PdfApp
// * @Date 2023/9/14 22:18
// * @Version 1.0
// **/
//public class PdfApp {
//    public static void main(String[] args) throws IOException {
//
//        //String targetPath = "F:\\BaiduNetdiskDownload\\周诚金-java开发简历_" + System.currentTimeMillis() + ".pdf";
//        //String sourcePath = "F:\\BaiduNetdiskDownload\\周诚金-java开发简历.docx";
//        String targetPath = "F:\\BaiduNetdiskDownload\\周诚金java4年开发简历.pdf";
//        String sourcePath = "F:\\BaiduNetdiskDownload\\简历.docx";
//        //itextConvert(targetPath, sourcePath);
//        AsposeUtil.wordToPdf(sourcePath,targetPath);
//
//    }
//
//    private static void itextConvert(String targetPath, String sourcePath) throws IOException {
//        // docx
//        XWPFDocument doc = new XWPFDocument(Files.newInputStream(Paths.get(sourcePath)));
//        PdfOptions options = PdfOptions.create();
//        // 中文字体处理
//        options.fontProvider(new IFontProvider() {
//
//            @Override
//            public Font getFont(String familyName, String encoding, float size, int style, java.awt.Color color) {
//                try {
//                    //BaseFont bfChinese = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
//                    BaseFont bfChinese = BaseFont.createFont("C:\\Windows\\Fonts\\simsun.ttc,0", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
//                    Font fontChinese = new Font(bfChinese, 12, style, color);
//                    if (familyName != null)
//                        fontChinese.setFamily(familyName);
//                    return fontChinese;
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    return null;
//                }
//            }
//        });
//        //pdf
//        PdfConverter.getInstance().convert(doc, Files.newOutputStream(Paths.get(targetPath)), options);
//    }
//}
