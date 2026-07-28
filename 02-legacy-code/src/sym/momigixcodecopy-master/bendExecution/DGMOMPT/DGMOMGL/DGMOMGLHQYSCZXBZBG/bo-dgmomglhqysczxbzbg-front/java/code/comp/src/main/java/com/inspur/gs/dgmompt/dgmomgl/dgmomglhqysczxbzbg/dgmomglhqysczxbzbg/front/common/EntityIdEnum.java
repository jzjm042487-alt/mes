package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common;

/**
 * @Author sym
 * @Date 2024:01:16 17:46:33
 **/
public enum EntityIdEnum {

    BBMETAID("7f251ff8-84a7-406c-ac43-7276aad701ae"),
    LJCRKMETAID("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8"),
    BZGLMETAID("d288c313-04e3-4c14-ad49-13784c1d011e"),
    SCGLMETAID("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b"),
    GSPUSERMETAID("c31ae4d9-8ee1-43ec-a526-09720fb3f4c9"),
    LJQDMETAID("e2c87bb3-4f92-4004-89e6-0b2a779d86aa"),
    LLDMETAID("797fe1e0-1500-4ae5-8b3e-a1ec70177f52"),
    WGJTWHMETAID("58b6edfa-f29e-44da-9c9b-6215f2908477"),
    DISPATCHERORDERMETAID("40f84b2e-8f64-4df3-a132-7bfffbd8bc83"),
    DISPATCHERDETIALMETAID("018220d8-3684-4e02-bc85-8b0043938394"),
    BATCHCOMPONENTORDERMETAID("e8fc0ae7-8956-48ef-9266-6d180350cdd5"),
    COMPONENTORDERMETAID("92a86773-bfc3-403b-91c3-e15b83cb448f"),
    REPORTWORKMETAID("35509577-8acd-4b36-a08d-6bbe939b66a9"),
    LINEMETAID("a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab"),
    WGJHMETAID("9d6ebf73-8d56-42e2-b455-e20aa66a1d38"),
    BHBZMETAID("92b33341-8dda-4725-8227-d16eebd1fb0a"),
    GZZXGLMETAID("44ba1714-b5c2-4218-8f5c-c875f4ac0768"),
    GXGLMETAID("42c78d65-dace-49be-915f-fc5271a0ec7a"),
    GXGNMETAID("49aff597-02f6-42ea-9a3e-018c7146443e"),
    BZGXWHMETAID("c2744734-4955-46ce-b6fe-f3906d72bbb5"),
    CQGLMETAID("3858dfbb-cb50-41df-bc14-c3d84d82f4ea"),
    KCYJPZMETAID("68ff0dcb-991b-4ab1-9a9c-89d0ded24666"),
    CKXXMETAID("e4f0b07e-1ded-4d38-8c3c-aec5464fec52"),
    WLXXMETAID("746dabd6-d7bc-4068-ae03-85124b5d74ba"),
    KZJJHMETAID("1ca6f985-c4be-43e4-bd50-6f811e0b9071"),
    ZZMETAID("10214c5e-f8fe-4985-9057-832d7f13057f"),
    RCLMETAID("18134ac8-f95e-4404-a688-14a028151e84"),
    LJPFMETAID("4a2c9153-43b8-4161-ac14-c72765247c96"),
    PLJUMETAID("48367479-04d9-4167-9a37-9a595a0753c0"),
    QFBMETAID("d0680bb2-01f4-494a-9ab1-fa69e7a5fd63");

    private String metaId;

    public String getMetaId() {
        return metaId;
    }

    public void setMetaId(String metaId) {
        this.metaId = metaId;
    }

    EntityIdEnum(String metaId){
        this.metaId = metaId;
    }


}
