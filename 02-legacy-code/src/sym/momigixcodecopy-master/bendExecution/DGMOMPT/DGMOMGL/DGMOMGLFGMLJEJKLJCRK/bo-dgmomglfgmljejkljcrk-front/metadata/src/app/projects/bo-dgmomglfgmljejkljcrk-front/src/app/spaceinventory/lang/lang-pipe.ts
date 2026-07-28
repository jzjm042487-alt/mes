
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/spaceinventory/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"modalcontainer_6873":"","QueryScheme/query-scheme-1/f3f37a49-ae78-4e91-83c4-affc4160e7de":"当前库存","QueryScheme/query-scheme-1/f3f37a49-ae78-4e91-83c4-affc4160e7de/placeHolder":"","momCurrentInventory_f3f37a49_xbq6":"当前库存","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/b81918a1-78aa-423f-9f56-199ff897023e":"主键","QueryScheme/query-scheme-1/b81918a1-78aa-423f-9f56-199ff897023e/placeHolder":"","QueryScheme/query-scheme-1/7cbcf175-26a3-4943-a6b3-f39b49e4eb06":"版本","QueryScheme/query-scheme-1/7cbcf175-26a3-4943-a6b3-f39b49e4eb06/placeHolder":"","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9":"仓库id","QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder":"","QueryScheme/query-scheme-1/fec068c3-2a3b-4028-a6b7-c3e65aabdcfd":"主键","QueryScheme/query-scheme-1/fec068c3-2a3b-4028-a6b7-c3e65aabdcfd/placeHolder":"","QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711":"仓库名称","QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711/placeHolder":"","QueryScheme/query-scheme-1/e01bdc0b-f79d-46dd-8cac-08c09c1acdf9":"仓库编码","QueryScheme/query-scheme-1/e01bdc0b-f79d-46dd-8cac-08c09c1acdf9/placeHolder":"","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f":"库区id","QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder":"","QueryScheme/query-scheme-1/e72eb7e3-9d3d-4173-8486-84690390fe5b":"主键","QueryScheme/query-scheme-1/e72eb7e3-9d3d-4173-8486-84690390fe5b/placeHolder":"","QueryScheme/query-scheme-1/6cec0807-d52d-4eef-b21a-94415b77bc58":"库区编码","QueryScheme/query-scheme-1/6cec0807-d52d-4eef-b21a-94415b77bc58/placeHolder":"","QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2":"库区名称","QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2/placeHolder":"","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98":"库区类型","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/placeHolder":"","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678":"入库货位","QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder":"","QueryScheme/query-scheme-1/769bcb8d-ee20-4f3e-9ca4-7509c3373f76":"主键","QueryScheme/query-scheme-1/769bcb8d-ee20-4f3e-9ca4-7509c3373f76/placeHolder":"","QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f":"货位","QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f/placeHolder":"","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347":"生产计划id","QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder":"","QueryScheme/query-scheme-1/d65d5ad7-9c08-49ff-8885-8c3e2de0f49c":"主键","QueryScheme/query-scheme-1/d65d5ad7-9c08-49ff-8885-8c3e2de0f49c/placeHolder":"","QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950":"工号","QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950/placeHolder":"","QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b":"部件图号","QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b/placeHolder":"","QueryScheme/query-scheme-1/b9020b98-748a-4dab-9bbd-688a920e847d":"部件名称","QueryScheme/query-scheme-1/b9020b98-748a-4dab-9bbd-688a920e847d/placeHolder":"","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5":"零件清单id","QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder":"","QueryScheme/query-scheme-1/df2bb42f-7bd9-4dea-91a4-61c6b9cddba2":"主键","QueryScheme/query-scheme-1/df2bb42f-7bd9-4dea-91a4-61c6b9cddba2/placeHolder":"","QueryScheme/query-scheme-1/7285b9e2-917a-4521-9fc4-46f2b6c20ced":"出产车间","QueryScheme/query-scheme-1/7285b9e2-917a-4521-9fc4-46f2b6c20ced/placeHolder":"","QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d":"零件图号","QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d/placeHolder":"","QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9":"零件编码","QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9/placeHolder":"","QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df":"零件名称","QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df/placeHolder":"","QueryScheme/query-scheme-1/a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2":"数量","QueryScheme/query-scheme-1/a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2/placeHolder":"","QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3":"材料","QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3/placeHolder":"","QueryScheme/query-scheme-1/693e3a60-f6b0-4234-959b-b8998996e93e":"单重","QueryScheme/query-scheme-1/693e3a60-f6b0-4234-959b-b8998996e93e/placeHolder":"","QueryScheme/query-scheme-1/521528ff-80b1-4406-b9ed-0df9b06bd832":"直径","QueryScheme/query-scheme-1/521528ff-80b1-4406-b9ed-0df9b06bd832/placeHolder":"","QueryScheme/query-scheme-1/b2c8bb36-26d1-4e54-a9b4-08860caf0a68":"壁厚","QueryScheme/query-scheme-1/b2c8bb36-26d1-4e54-a9b4-08860caf0a68/placeHolder":"","QueryScheme/query-scheme-1/b398cfc7-2409-4603-aa56-0ae9dcb473b2":"长度","QueryScheme/query-scheme-1/b398cfc7-2409-4603-aa56-0ae9dcb473b2/placeHolder":"","QueryScheme/query-scheme-1/deb17f70-f4a8-45ae-a680-5caddbbdeb7a":"宽度","QueryScheme/query-scheme-1/deb17f70-f4a8-45ae-a680-5caddbbdeb7a/placeHolder":"","QueryScheme/query-scheme-1/9d02e229-45aa-40fa-af51-8f42cef2e139":"高度","QueryScheme/query-scheme-1/9d02e229-45aa-40fa-af51-8f42cef2e139/placeHolder":"","QueryScheme/query-scheme-1/cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8":"下料尺寸","QueryScheme/query-scheme-1/cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8/placeHolder":"","QueryScheme/query-scheme-1/75293b16-f7f4-4371-aa7b-0ca5cba446eb":"工艺路线","QueryScheme/query-scheme-1/75293b16-f7f4-4371-aa7b-0ca5cba446eb/placeHolder":"","QueryScheme/query-scheme-1/4b0eb134-f9e0-454e-938f-13088472eca8":"厚度","QueryScheme/query-scheme-1/4b0eb134-f9e0-454e-938f-13088472eca8/placeHolder":"","QueryScheme/query-scheme-1/1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/1e36d3fe-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/1e36d3fe-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/1e36d3fe-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/1e36d3fe-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/1e36d3fe-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/1e36d3fe-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/b5eb28da-3b5a-4219-a02e-b213d9e27c75":"箱号","QueryScheme/query-scheme-1/b5eb28da-3b5a-4219-a02e-b213d9e27c75/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"货位库存","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-18cz":"移库","page-main":"","data-grid-component-ref":"","modalcontainer_5640":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouseId_MomWarehouseName_229861ac_vn0e":"仓库名称","momReservoirArea_MomReservoirArea_MomReservoirAreaName_90ed12d0_aczy":"库区名称","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_07f156ba_xo5t":"货位","momProductionPlan_MomProductionPlan_momJobNumber_92ab420d_5ia1":"工号","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_25be7e0f_fgrm":"部件图号","momPartList_MomPartList_Drawing_65bb48d7_nrii":"零件图号","momPartList_MomPartList_CompCode_4d91eedb_ps1p":"零件编码","momPartList_MomPartList_CompName_12dae13d_a9b8":"零件名称","momPartList_MomPartList_Mrl_75239981_61vn":"材料","momPartList_MomPartList_SingleWeight_693e3a60_e1qj":"单重","momPartList_MomPartList_Diameter_521528ff_etak":"直径","momPartList_MomPartList_WallThick_b2c8bb36_k3xn":"壁厚","momPartList_MomPartList_Len_b398cfc7_w72p":"长度","momPartList_MomPartList_Width_deb17f70_sl90":"宽度","momPartList_MomPartList_Height_9d02e229_z55q":"高度","momPartList_MomPartList_Thick_4b0eb134_b8tq":"厚度","currentInventory_5ae4918d_f5nb":"当前·库存","momBoxNo_b5eb28da_ykxf":"箱号","modalcontainer_5640_movestorewh_TextBox/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/placeHolder":"","modalcontainer_5640_movestorewh_root-component":"","modalcontainer_5640_movestorewh_root-layout":"","modalcontainer_5640_movestorewh_page-layout":"","modalcontainer_5640_movestorewh_page-container":"","modalcontainer_5640_movestorewh_page-header":"","modalcontainer_5640_movestorewh_header-nav":"","modalcontainer_5640_movestorewh_header-title-container":"","modalcontainer_5640_movestorewh_page-header-title":"","modalcontainer_5640_movestorewh_title":"移库弹窗","modalcontainer_5640_movestorewh_page-header-toolbar":"","modalcontainer_5640_movestorewh_button-add":"新增","modalcontainer_5640_movestorewh_button-edit":"编辑","modalcontainer_5640_movestorewh_basic-form-component-ref":"","modalcontainer_5640_movestorewh_footer-buttons":"","modalcontainer_5640_movestorewh_button-save":"保存","modalcontainer_5640_movestorewh_button-cancel":"取消","modalcontainer_5640_movestorewh_basic-form-component":"","modalcontainer_5640_movestorewh_basic-form-section":"","modalcontainer_5640_movestorewh_Section/basic-form-section/mainTitle":"","modalcontainer_5640_movestorewh_Section/basic-form-section/subTitle":"","modalcontainer_5640_movestorewh_basic-form-layout":"","modalcontainer_5640_movestorewh_momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv":"移入货位","modalcontainer_5640_movestorewh_LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/placeHolder":"","modalcontainer_5640_movestorewh_LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/dialogTitle":"","modalcontainer_5640_movestorewh_momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt":"移入库区","modalcontainer_5640_movestorewh_TextBox/momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt/placeHolder":"","modalcontainer_5640_movestorewh_moveNumber_1a711bb5_626k":"移库数量","modalcontainer_5640_movestorewh_NumberSpinner/moveNumber_1a711bb5_626k/placeHolder":"","modalcontainer_5640_movestorewh_momBoxNoIn_1c11cff7_d14a":"箱号","modalcontainer_5640_movestorewh_TextBox/momBoxNoIn_1c11cff7_d14a/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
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
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "spaceinventory/" + langCode + ".json";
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
