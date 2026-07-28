
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/inventoryquery/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/45a46846-0db3-47ff-9dae-0d24794ed569":"物料编码","QueryScheme/query-scheme-1/45a46846-0db3-47ff-9dae-0d24794ed569/placeHolder":"","QueryScheme/query-scheme-1/64337819-d551-4640-8e8a-f3c36dea3c5f":"物料名称","QueryScheme/query-scheme-1/64337819-d551-4640-8e8a-f3c36dea3c5f/placeHolder":"","QueryScheme/query-scheme-1/09fb5ecd-47ec-492a-b335-0f0a0cab026a":"牌号","QueryScheme/query-scheme-1/09fb5ecd-47ec-492a-b335-0f0a0cab026a/placeHolder":"","QueryScheme/query-scheme-1/292b5369-f67b-425e-ae4d-8bc7cf0f7ef6":"规格","QueryScheme/query-scheme-1/292b5369-f67b-425e-ae4d-8bc7cf0f7ef6/placeHolder":"","QueryScheme/query-scheme-1/09b886f5-d2dc-4471-8357-7ee8346b227e":"是否专用","QueryScheme/query-scheme-1/09b886f5-d2dc-4471-8357-7ee8346b227e/placeHolder":"","QueryScheme/query-scheme-1/09b886f5-d2dc-4471-8357-7ee8346b227e/control/enumValues/0":"否","QueryScheme/query-scheme-1/09b886f5-d2dc-4471-8357-7ee8346b227e/control/enumValues/1":"是","QueryScheme/query-scheme-1/4a7ef509-f4f0-41d3-b796-15d7c319117c":"单位","QueryScheme/query-scheme-1/4a7ef509-f4f0-41d3-b796-15d7c319117c/placeHolder":"","QueryScheme/query-scheme-1/30679cec-2c2d-49e7-8508-f1f1d794e792":"可用库存","QueryScheme/query-scheme-1/30679cec-2c2d-49e7-8508-f1f1d794e792/placeHolder":"","QueryScheme/query-scheme-1/9b4096ce-7d48-42a3-b405-fd65dcec2884":"待出库数量","QueryScheme/query-scheme-1/9b4096ce-7d48-42a3-b405-fd65dcec2884/placeHolder":"","QueryScheme/query-scheme-1/a169e2b9-241e-408c-8ed6-fa82b147f919":"实物库存","QueryScheme/query-scheme-1/a169e2b9-241e-408c-8ed6-fa82b147f919/placeHolder":"","QueryScheme/query-scheme-1/d688d4c5-c8ad-4c38-b715-25420a134d62":"可领用库存","QueryScheme/query-scheme-1/d688d4c5-c8ad-4c38-b715-25420a134d62/placeHolder":"","momAvailableStock_30679cec_acl1":"可用库存","momOutBoundQuantity_9b4096ce_ryz7":"待出库数量","momPhysicallnventory_a169e2b9_9qkc":"实物库存","momCollectibleQuantity_d688d4c5_w9vr":"可领用库存","momMaterialId_MomMaterialId_MomPeriodValidity_89f85fe7_y10t":"有效期","momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_568360d1_co00":"库区名称","momReservoirAreaId_MomReservoirArea_MomReservoirAreaType_1961cecc_6zbf":"库区类型","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaType_1961cecc_6zbf/enumData/0":"普通存储","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaType_1961cecc_6zbf/enumData/1":"烘焙存储","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaType_1961cecc_6zbf/enumData/2":"在制品存储","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaType_1961cecc_6zbf/enumData/3":"超期检修存储","momWarehouseId_MomWarehouse_MomWarehouseName_e07f72d0_o3vq":"仓库名称","momMaterialId_MomMaterialId_MomMaterialName_61c59b86_k8zg":"物料名称","momMaterialId_MomMaterialId_MomMaterialCode_42edc6ae_xk6k":"物料编码","momMaterialId_MomMaterialId_MomSpecifications_513b777d_uwxb":"规格","momMaterialId_MomMaterialId_MomMark_ced8307f_4ay2":"牌号","momMaterialId_MomMaterialId_MomIsSpecialUse_8db82204_0c0z":"是否专用","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_8db82204_0c0z/enumData/0":"否","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_8db82204_0c0z/enumData/1":"是","momMaterialId_MomMaterialId_MomUnit_0b15c793_8nax":"单位","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/7b063135-21fd-4463-aada-6e762c479b10":"主键","QueryScheme/query-scheme-1/7b063135-21fd-4463-aada-6e762c479b10/placeHolder":"","QueryScheme/query-scheme-1/974278b3-47c3-45f4-a567-cbd01a15e75c":"版本","QueryScheme/query-scheme-1/974278b3-47c3-45f4-a567-cbd01a15e75c/placeHolder":"","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227":"出入库明细id","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227/placeHolder":"","QueryScheme/query-scheme-1/c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/c63cd4ed-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/c63cd4ed-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/c63cd4ed-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/c63cd4ed-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/c63cd4ed-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/c63cd4ed-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/c63cd4ed-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/af5770d8-1bd6-4434-9259-46b8ce248d57":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/af5770d8-1bd6-4434-9259-46b8ce248d57/placeHolder":"","QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/placeHolder":"","QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/control/enumValues/true":"true","QueryScheme/query-scheme-1/724dc64d-b099-4f8a-83c3-c1460a401e5f/control/enumValues/false":"false","QueryScheme/query-scheme-1/402629e7-a95e-4729-bb59-27b9f521a590":"数据所属车间","QueryScheme/query-scheme-1/402629e7-a95e-4729-bb59-27b9f521a590/placeHolder":"","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e":"仓库id","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e/placeHolder":"","QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba":"仓库名称","QueryScheme/query-scheme-1/e07f72d0-cc03-494e-8739-d5c724a222ba/placeHolder":"","QueryScheme/query-scheme-1/6a96a972-9d25-4c4d-8650-5837817bffb9":"仓库编码","QueryScheme/query-scheme-1/6a96a972-9d25-4c4d-8650-5837817bffb9/placeHolder":"","QueryScheme/query-scheme-1/146933a0-df72-408b-9bed-9901e249cd04":"仓库负责人","QueryScheme/query-scheme-1/146933a0-df72-408b-9bed-9901e249cd04/placeHolder":"","QueryScheme/query-scheme-1/0499a807-ebb4-4462-8345-e8f6fdc67de0":"所属工厂","QueryScheme/query-scheme-1/0499a807-ebb4-4462-8345-e8f6fdc67de0/placeHolder":"","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0":"库区id","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0/placeHolder":"","QueryScheme/query-scheme-1/b526ec84-0079-4f61-aea2-4316f2cd738f":"库区编码","QueryScheme/query-scheme-1/b526ec84-0079-4f61-aea2-4316f2cd738f/placeHolder":"","QueryScheme/query-scheme-1/568360d1-855f-4ebb-a70a-e8d46cf289c5":"库区名称","QueryScheme/query-scheme-1/568360d1-855f-4ebb-a70a-e8d46cf289c5/placeHolder":"","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e":"库区类型","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/placeHolder":"","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/1961cecc-1679-4704-9846-6f20c225b18e/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e":"物料信息id","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e/placeHolder":"","QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439":"物料编码","QueryScheme/query-scheme-1/42edc6ae-5134-4afe-a4a6-b5466e4e6439/placeHolder":"","QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059":"物料名称","QueryScheme/query-scheme-1/61c59b86-4912-456c-ac41-61c26e946059/placeHolder":"","QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f":"规格","QueryScheme/query-scheme-1/513b777d-2832-4dd8-a701-c1c4b533665f/placeHolder":"","QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428":"牌号","QueryScheme/query-scheme-1/ced8307f-ba02-4cee-998f-3adc70665428/placeHolder":"","QueryScheme/query-scheme-1/89f85fe7-a067-4a47-bda8-f620f263aa0e":"有效期","QueryScheme/query-scheme-1/89f85fe7-a067-4a47-bda8-f620f263aa0e/placeHolder":"","QueryScheme/query-scheme-1/0b15c793-b999-43e2-8fb0-8a98112f3b72":"单位","QueryScheme/query-scheme-1/0b15c793-b999-43e2-8fb0-8a98112f3b72/placeHolder":"","QueryScheme/query-scheme-1/28e03313-3bea-43b9-9053-bd9fe3770127":"数量","QueryScheme/query-scheme-1/28e03313-3bea-43b9-9053-bd9fe3770127/placeHolder":"","QueryScheme/query-scheme-1/ae0d14dd-62df-4b76-abfc-e6fffcb13246":"超期时间","QueryScheme/query-scheme-1/ae0d14dd-62df-4b76-abfc-e6fffcb13246/placeHolder":"","QueryScheme/query-scheme-1/0758ac98-66d7-4d9a-b440-29fe3478b4cb":"工号","QueryScheme/query-scheme-1/0758ac98-66d7-4d9a-b440-29fe3478b4cb/placeHolder":"","QueryScheme/query-scheme-1/accd3035-fbe4-4658-97b0-9fc1609786f2":"检验编码","QueryScheme/query-scheme-1/accd3035-fbe4-4658-97b0-9fc1609786f2/placeHolder":"","QueryScheme/query-scheme-1/15f1a064-5e80-4cf0-a0d9-420775479b50":"发放时间","QueryScheme/query-scheme-1/15f1a064-5e80-4cf0-a0d9-420775479b50/placeHolder":"","QueryScheme/query-scheme-1/870fc968-4a80-46d5-9478-373d4c097d9e":"库存上限","QueryScheme/query-scheme-1/870fc968-4a80-46d5-9478-373d4c097d9e/placeHolder":"","QueryScheme/query-scheme-1/c602c934-aa83-4beb-be5d-7eddf24e4389":"库存下限","QueryScheme/query-scheme-1/c602c934-aa83-4beb-be5d-7eddf24e4389/placeHolder":"","QueryScheme/query-scheme-1/5098bd19-6472-407b-8bd9-92cdf54794a2":"标准烘焙时间","QueryScheme/query-scheme-1/5098bd19-6472-407b-8bd9-92cdf54794a2/placeHolder":"","QueryScheme/query-scheme-1/fcbaf038-59e1-43cb-87e6-766d1b7fd403":"烘焙时间上限","QueryScheme/query-scheme-1/fcbaf038-59e1-43cb-87e6-766d1b7fd403/placeHolder":"","QueryScheme/query-scheme-1/c0d8dece-c676-4ca9-8930-d1d5bf69d38c":"烘焙时间下限","QueryScheme/query-scheme-1/c0d8dece-c676-4ca9-8930-d1d5bf69d38c/placeHolder":"","QueryScheme/query-scheme-1/51eae341-d8d9-48ba-92d3-603b43c01bad":"标准烘焙温度","QueryScheme/query-scheme-1/51eae341-d8d9-48ba-92d3-603b43c01bad/placeHolder":"","QueryScheme/query-scheme-1/f1c4cf3d-d307-4633-bc81-3ed311f14c12":"烘焙温度上限","QueryScheme/query-scheme-1/f1c4cf3d-d307-4633-bc81-3ed311f14c12/placeHolder":"","QueryScheme/query-scheme-1/067d4387-784c-4673-991e-1dd49f763de6":"烘焙温度下限","QueryScheme/query-scheme-1/067d4387-784c-4673-991e-1dd49f763de6/placeHolder":"","QueryScheme/query-scheme-1/d4f33f10-446d-427a-9fa7-3162cfb7075d":"常规最大烘焙次数","QueryScheme/query-scheme-1/d4f33f10-446d-427a-9fa7-3162cfb7075d/placeHolder":"","QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c":"是否核电","QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/placeHolder":"","QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/control/enumValues/0":"否","QueryScheme/query-scheme-1/813a9ccf-2c60-493e-bdc3-d68c46a1b67c/control/enumValues/1":"是","QueryScheme/query-scheme-1/58fcaa25-33a3-440b-9eef-be765c879911":"核电最大烘焙次数","QueryScheme/query-scheme-1/58fcaa25-33a3-440b-9eef-be765c879911/placeHolder":"","QueryScheme/query-scheme-1/bdbc132f-4373-49b0-ba13-ed59a223c847":"出库时长限制","QueryScheme/query-scheme-1/bdbc132f-4373-49b0-ba13-ed59a223c847/placeHolder":"","QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6":"是否专用","QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/placeHolder":"","QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/control/enumValues/0":"否","QueryScheme/query-scheme-1/8db82204-e931-44fa-a418-a35e652983f6/control/enumValues/1":"是","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"库存查询","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momwarehousename_05b0498a_3ayd":"仓库名称","mommaterialname_f54a4350_rvaf":"物料名称","mommaterialcode_d81fd75a_ibtu":"物料编码","momspecifications_ac2a23a2_45zl":"规格","mommark_c74a4a0c_gcwn":"牌号","momisspecialuse_25607328_uom0":"是否专用","momunit_2e50a0f0_mlu0":"单位","momAvailableStock_527bb0e3_7ule":"可用库存","momOutBoundQuantity_bd059468_mc3f":"待出库数量","momPhysicallnventory_d750876f_f0gk":"实物库存","momCollectibleQuantity_13236861_0x5x":"可领用库存"}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string) {
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "inventoryquery/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
