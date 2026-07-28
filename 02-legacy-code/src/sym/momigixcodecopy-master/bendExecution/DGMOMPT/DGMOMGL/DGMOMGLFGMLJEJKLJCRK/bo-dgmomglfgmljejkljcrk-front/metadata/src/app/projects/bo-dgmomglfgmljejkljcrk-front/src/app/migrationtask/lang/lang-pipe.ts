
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/migrationtask/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/61a35e50-78c5-4989-9571-c61b67447006":"主键","QueryScheme/query-scheme-1/61a35e50-78c5-4989-9571-c61b67447006/placeHolder":"","QueryScheme/query-scheme-1/9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9":"版本","QueryScheme/query-scheme-1/9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9/placeHolder":"","QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7":"任务编号","QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7/placeHolder":"","QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0":"入库仓库id","QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0/placeHolder":"","QueryScheme/query-scheme-1/723f49d8-939c-447f-988b-cc131bf069ee":"主键","QueryScheme/query-scheme-1/723f49d8-939c-447f-988b-cc131bf069ee/placeHolder":"","QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686":"仓库名称","QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686/placeHolder":"","QueryScheme/query-scheme-1/dbf61d05-db22-4507-a593-333e90738319":"仓库编码","QueryScheme/query-scheme-1/dbf61d05-db22-4507-a593-333e90738319/placeHolder":"","QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab":"生产计划id","QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab/placeHolder":"","QueryScheme/query-scheme-1/b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4":"主键","QueryScheme/query-scheme-1/b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4/placeHolder":"","QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5":"工号","QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5/placeHolder":"","QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad":"部件图号","QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad/placeHolder":"","QueryScheme/query-scheme-1/b0ead1e0-9732-4d33-bb69-603d09333710":"部件名称","QueryScheme/query-scheme-1/b0ead1e0-9732-4d33-bb69-603d09333710/placeHolder":"","QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9":"零件清单id","QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9/placeHolder":"","QueryScheme/query-scheme-1/0289d428-e4f8-4b91-b2f9-f93d67de4593":"主键","QueryScheme/query-scheme-1/0289d428-e4f8-4b91-b2f9-f93d67de4593/placeHolder":"","QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b":"零件图号","QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b/placeHolder":"","QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634":"零件编码","QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634/placeHolder":"","QueryScheme/query-scheme-1/418565d3-b679-48ed-b410-6a7680a9d6cb":"零件名称","QueryScheme/query-scheme-1/418565d3-b679-48ed-b410-6a7680a9d6cb/placeHolder":"","QueryScheme/query-scheme-1/a8394161-b365-47f2-ba68-9831fb20a5c1":"数量","QueryScheme/query-scheme-1/a8394161-b365-47f2-ba68-9831fb20a5c1/placeHolder":"","QueryScheme/query-scheme-1/4925a540-4df4-41f2-9696-504985a69eef":"材料","QueryScheme/query-scheme-1/4925a540-4df4-41f2-9696-504985a69eef/placeHolder":"","QueryScheme/query-scheme-1/13bc01b4-35a5-413e-af6f-9f611fd51fde":"单重","QueryScheme/query-scheme-1/13bc01b4-35a5-413e-af6f-9f611fd51fde/placeHolder":"","QueryScheme/query-scheme-1/963ce1cd-e43f-4166-93a5-781e9a578eb9":"总重","QueryScheme/query-scheme-1/963ce1cd-e43f-4166-93a5-781e9a578eb9/placeHolder":"","QueryScheme/query-scheme-1/2689d861-4b1a-4ec6-822c-fa7532a3fbf9":"直径","QueryScheme/query-scheme-1/2689d861-4b1a-4ec6-822c-fa7532a3fbf9/placeHolder":"","QueryScheme/query-scheme-1/bbdd0762-e2a3-4e4c-a50f-7368b5a99da7":"壁厚","QueryScheme/query-scheme-1/bbdd0762-e2a3-4e4c-a50f-7368b5a99da7/placeHolder":"","QueryScheme/query-scheme-1/36968b9e-04ed-48b9-87a8-84c61210d327":"长度","QueryScheme/query-scheme-1/36968b9e-04ed-48b9-87a8-84c61210d327/placeHolder":"","QueryScheme/query-scheme-1/d96ed2df-33c6-4c9f-b494-c922e8cb74bc":"宽度","QueryScheme/query-scheme-1/d96ed2df-33c6-4c9f-b494-c922e8cb74bc/placeHolder":"","QueryScheme/query-scheme-1/328fc26a-c641-4247-b052-e4bf23d17439":"高度","QueryScheme/query-scheme-1/328fc26a-c641-4247-b052-e4bf23d17439/placeHolder":"","QueryScheme/query-scheme-1/5efb75c5-40f7-4ed4-986d-3e7f1edfbf08":"厚度","QueryScheme/query-scheme-1/5efb75c5-40f7-4ed4-986d-3e7f1edfbf08/placeHolder":"","QueryScheme/query-scheme-1/48c48275-ee79-44bc-8a73-d58c3d446fe3":"下料尺寸","QueryScheme/query-scheme-1/48c48275-ee79-44bc-8a73-d58c3d446fe3/placeHolder":"","QueryScheme/query-scheme-1/c47a8b5d-62a7-43a8-9f5e-77b8c443a105":"工艺路线","QueryScheme/query-scheme-1/c47a8b5d-62a7-43a8-9f5e-77b8c443a105/placeHolder":"","QueryScheme/query-scheme-1/e565cccf-9116-4b7a-af72-863a56163109":"PLM零件规格","QueryScheme/query-scheme-1/e565cccf-9116-4b7a-af72-863a56163109/placeHolder":"","QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119":"移出库区","QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119/placeHolder":"","QueryScheme/query-scheme-1/c5aaae90-b082-495e-bebc-31c4552bc643":"主键","QueryScheme/query-scheme-1/c5aaae90-b082-495e-bebc-31c4552bc643/placeHolder":"","QueryScheme/query-scheme-1/544db75f-1a0e-478f-b08e-c3f280d82870":"库区名称","QueryScheme/query-scheme-1/544db75f-1a0e-478f-b08e-c3f280d82870/placeHolder":"","QueryScheme/query-scheme-1/c696c85a-f1f5-47e2-8ec1-f35132de3f20":"库区编码","QueryScheme/query-scheme-1/c696c85a-f1f5-47e2-8ec1-f35132de3f20/placeHolder":"","QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc":"移入库区","QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc/placeHolder":"","QueryScheme/query-scheme-1/473ed55d-d8e4-4813-9090-03ae680f1985":"主键","QueryScheme/query-scheme-1/473ed55d-d8e4-4813-9090-03ae680f1985/placeHolder":"","QueryScheme/query-scheme-1/a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f":"库区名称","QueryScheme/query-scheme-1/a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f/placeHolder":"","QueryScheme/query-scheme-1/81ea9da8-5b69-4083-bf38-ceda856c1b07":"库区编码","QueryScheme/query-scheme-1/81ea9da8-5b69-4083-bf38-ceda856c1b07/placeHolder":"","QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19":"移出货位","QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19/placeHolder":"","QueryScheme/query-scheme-1/892f5b7d-be44-4cb8-ba85-4ad7220604a5":"主键","QueryScheme/query-scheme-1/892f5b7d-be44-4cb8-ba85-4ad7220604a5/placeHolder":"","QueryScheme/query-scheme-1/09fd900b-181e-4255-a590-6a2458fa52d2":"货位","QueryScheme/query-scheme-1/09fd900b-181e-4255-a590-6a2458fa52d2/placeHolder":"","QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b":"移入货位","QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b/placeHolder":"","QueryScheme/query-scheme-1/66474a93-9b54-459b-81fc-a3756ca35618":"主键","QueryScheme/query-scheme-1/66474a93-9b54-459b-81fc-a3756ca35618/placeHolder":"","QueryScheme/query-scheme-1/e2863d81-b30b-4c8f-b28e-fe4184fdea1d":"货位","QueryScheme/query-scheme-1/e2863d81-b30b-4c8f-b28e-fe4184fdea1d/placeHolder":"","QueryScheme/query-scheme-1/a6fa816f-33ed-4a51-92db-956f2609cd7a":"移出箱号","QueryScheme/query-scheme-1/a6fa816f-33ed-4a51-92db-956f2609cd7a/placeHolder":"","QueryScheme/query-scheme-1/c6ccf413-d852-46b2-ba93-b86c3f9c0d41":"移入箱号","QueryScheme/query-scheme-1/c6ccf413-d852-46b2-ba93-b86c3f9c0d41/placeHolder":"","QueryScheme/query-scheme-1/cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb":"移库时间","QueryScheme/query-scheme-1/cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb/placeHolder":"","QueryScheme/query-scheme-1/6af243b8-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/6af243b8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/6af243b8-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/6af243b8-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/6af243b8-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/6af243b8-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/6af243b8-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/6af243b8-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f":"操作人员","QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f/placeHolder":"","QueryScheme/query-scheme-1/ee460f34-f3a2-45fb-95f2-58dfececa514":"ID","QueryScheme/query-scheme-1/ee460f34-f3a2-45fb-95f2-58dfececa514/placeHolder":"","QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90":"操作人员","QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90/placeHolder":"","QueryScheme/query-scheme-1/931d2f1e-9218-460e-b6bf-b36368aba5ad":"编号","QueryScheme/query-scheme-1/931d2f1e-9218-460e-b6bf-b36368aba5ad/placeHolder":"","QueryScheme/query-scheme-1/9d5f250b-a5f7-421b-9097-92311ac9fd90":"移库数量","QueryScheme/query-scheme-1/9d5f250b-a5f7-421b-9097-92311ac9fd90/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"移库任务明细","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momTaskId_5d20bc03_06qa":"任务编号","momWarehouseId_MomWarehouseId_MomWarehouseName_495e6b81_h3cw":"仓库名称","momProductionPlan_MomProductionPlan_momJobNumber_d19acfa5_73hw":"工号","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_dcb0154a_n04g":"部件图号","momProductionPlan_MomProductionPlan_momPartsDrawingName_b0ead1e0_hfk5":"部件名称","momPartList_MomPartList_Drawing_340770d4_6z69":"零件图号","momPartList_MomPartList_CompName_418565d3_gbvt":"零件名称","momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_544db75f_tkra":"库区名称","momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_a8dad8ed_x87i":"库区名称","momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_09fd900b_l649":"货位","momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_e2863d81_b3c8":"货位","momBoxNoOut_a6fa816f_mpxx":"移出箱号","momBoxNoIn_c6ccf413_hzj0":"移入箱号","momDataTime_cb7be4a9_k265":"移库时间","momHandledBy_MomHandledBy_Name_a8952ba5_apoq":"操作人员","moveNumber_9d5f250b_6t1w":"移库数量"}};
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
          const versionKey = "migrationtask/" + langCode + ".json";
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
