package com.ruoyi.system.domain.vo;

import java.util.List;

public class CLassTreeVo {
    private Long id;
    private String label;
    private List<CLassTreeVo> children;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<CLassTreeVo> getChildren() {
        return children;
    }

    public void setChildren(List<CLassTreeVo> children) {
        this.children = children;
    }
}
