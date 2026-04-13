package communication.communica.Model;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Date;
public class ScrapManageModel {

    private Integer autonum;
    private Integer isDestroy;  //是否销毁
    private String deliverer;  //交接人,运保人,personName1
    private String destroyer;  //销毁人
    private Date destructionDate; //销毁时间

    public ScrapManageModel(){}

    public ScrapManageModel(int autonum, int isDestroy, String deliverer, String destroyer, Date destructionDate){
        this.autonum = autonum;
        this.isDestroy = isDestroy;
        this.deliverer = deliverer;
        this.destroyer = destroyer;
        this.destructionDate = destructionDate;
    }

    // 从JSON字符串构建对象的构造方法
    public ScrapManageModel(String jsonString) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        // 将JSON字符串转换为当前类的实例
        ScrapManageModel model = objectMapper.readValue(jsonString, ScrapManageModel.class);

        // 复制属性值
        this.autonum = model.autonum;
        this.isDestroy = model.isDestroy;
        this.deliverer = model.deliverer;
        this.destroyer = model.destroyer;
        this.destructionDate = model.destructionDate;
    }

    // 将当前对象转换为JSON字符串
    public String toJson() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        // 忽略值为null的字段
        objectMapper.setSerializationInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL);
        return objectMapper.writeValueAsString(this);
    }

    public Integer getAutonum() {
        return autonum;
    }

    public void setAutonum(Integer autonum) {
        this.autonum = autonum;
    }

    public Integer getIsDestroy() {
        return isDestroy;
    }

    public void setIsDestroy(Integer isDestroy) {
        this.isDestroy = isDestroy;
    }

    public String getDeliverer() {
        return deliverer;
    }

    public void setDeliverer(String deliverer) {
        this.deliverer = deliverer;
    }

    public String getDestroyer() {
        return destroyer;
    }

    public void setDestroyer(String destroyer) {
        this.destroyer = destroyer;
    }

    public Date getDestructionDate() {
        return destructionDate;
    }

    public void setDestructionDate(Date destructionDate) {
        this.destructionDate = destructionDate;
    }
}
