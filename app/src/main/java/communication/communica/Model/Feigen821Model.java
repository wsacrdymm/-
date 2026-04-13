package communication.communica.Model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Feigen821Model {
    // 自增主键（假设 autonum 是自增列，插入时无需手动赋值）
    private Integer autonum;
    private Integer id;        // 列名：ID
    private Integer fh;        // 列名：fh（非空）
    private Integer qishi;     // 列名：qishi（允许空）
    private Integer zhongzhi;  // 列名：zhongzhi（允许空）
    private Integer qishim;    // 列名：qishim（允许空）
    private Integer zhongzhim; // 列名：zhongzhim（允许空）
    private String xuhao;      // 列名：xuhao（nvarchar(50)，允许空）
    private String miaoshu;    // 列名：miaoshu（varchar(MAX)，允许空）
    private String juanhao;    // 列名：juanhao（varchar(50)，允许空）
    private String jiluren;    // 列名：jiluren（nchar(10)，允许空）
    private String tbbarcodeS; // 列名：tbbarcode_s（nvarchar(50)，允许空）
    private String tbbarcodeE; // 列名：tbbarcode_e（nvarchar(50)，允许空）
    private String zuofeizhonglei; // 列名：zuofeizhonglei（nvarchar(50)，允许空）
    private String zhengfu;    // 列名：zhengfu（nchar(10)，允许空）
    private Integer deleteLength; // 列名：DeleteLength（int，允许空）

    // 无参构造方法（JSON反序列化需要）
    public Feigen821Model() {}

    // 从JSON字符串构建对象的构造方法
    public Feigen821Model(String jsonString) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        // 将JSON字符串转换为当前类的实例
        Feigen821Model model = objectMapper.readValue(jsonString, Feigen821Model.class);

        // 复制属性值
        this.autonum = model.autonum;
        this.id = model.id;
        this.fh = model.fh;
        this.qishi = model.qishi;
        this.zhongzhi = model.zhongzhi;
        this.qishim = model.qishim;
        this.zhongzhim = model.zhongzhim;
        this.xuhao = model.xuhao;
        this.miaoshu = model.miaoshu;
        this.juanhao = model.juanhao;
        this.jiluren = model.jiluren;
        this.tbbarcodeS = model.tbbarcodeS;
        this.tbbarcodeE = model.tbbarcodeE;
        this.zuofeizhonglei = model.zuofeizhonglei;
        this.zhengfu = model.zhengfu;
        this.deleteLength = model.deleteLength;
    }

    // 将当前对象转换为JSON字符串
    public String toJson() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        // 忽略值为null的字段
        objectMapper.setSerializationInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL);
        return objectMapper.writeValueAsString(this);
    }

    // --- 以下是所有属性的Getter和Setter方法 ---
    public Integer getAutonum() {
        return autonum;
    }

    public void setAutonum(Integer autonum) {
        this.autonum = autonum;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getFh() {
        return fh;
    }

    public void setFh(Integer fh) {
        this.fh = fh;
    }

    public Integer getQishi() {
        return qishi;
    }

    public void setQishi(Integer qishi) {
        this.qishi = qishi;
    }

    public Integer getZhongzhi() {
        return zhongzhi;
    }

    public void setZhongzhi(Integer zhongzhi) {
        this.zhongzhi = zhongzhi;
    }

    public Integer getQishim() {
        return qishim;
    }

    public void setQishim(Integer qishim) {
        this.qishim = qishim;
    }

    public Integer getZhongzhim() {
        return zhongzhim;
    }

    public void setZhongzhim(Integer zhongzhim) {
        this.zhongzhim = zhongzhim;
    }

    public String getXuhao() {
        return xuhao;
    }

    public void setXuhao(String xuhao) {
        this.xuhao = xuhao;
    }

    public String getMiaoshu() {
        return miaoshu;
    }

    public void setMiaoshu(String miaoshu) {
        this.miaoshu = miaoshu;
    }

    public String getJuanhao() {
        return juanhao;
    }

    public void setJuanhao(String juanhao) {
        this.juanhao = juanhao;
    }

    public String getJiluren() {
        return jiluren;
    }

    public void setJiluren(String jiluren) {
        this.jiluren = jiluren;
    }

    public String getTbbarcodeS() {
        return tbbarcodeS;
    }

    public void setTbbarcodeS(String tbbarcodeS) {
        this.tbbarcodeS = tbbarcodeS;
    }

    public String getTbbarcodeE() {
        return tbbarcodeE;
    }

    public void setTbbarcodeE(String tbbarcodeE) {
        this.tbbarcodeE = tbbarcodeE;
    }

    public String getZuofeizhonglei() {
        return zuofeizhonglei;
    }

    public void setZuofeizhonglei(String zuofeizhonglei) {
        this.zuofeizhonglei = zuofeizhonglei;
    }

    public String getZhengfu() {
        return zhengfu;
    }

    public void setZhengfu(String zhengfu) {
        this.zhengfu = zhengfu;
    }

    public Integer getDeleteLength() {
        return deleteLength;
    }

    public void setDeleteLength(Integer deleteLength) {
        this.deleteLength = deleteLength;
    }
}
