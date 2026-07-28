
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer3328ljckwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer3328ljckwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3328ljckwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer3328ljckwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer3328ljckwhmomWarehouseIdMomWarehouseIdMomWarehouseNameClearHandler } from '../../viewmodels/handlers/momwarehouseidmomwarehouseidmomwarehousenameclearhandler';
import { Modalcontainer3328ljckwhmomProductionPlanMomProductionPlanmomJobNumberBeforeShowHandler } from '../../viewmodels/handlers/momproductionplanmomproductionplanmomjobnumberbeforeshowhandler';
import { Modalcontainer3328ljckwhbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1Handler } from '../../viewmodels/handlers/basicformviewmodelmomwarehouseidmomwarehouseidmomwarehousenameclear1handler';
import { Modalcontainer3328ljckwhbasicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1Handler } from '../../viewmodels/handlers/basicformviewmodelmomproductionplanmomproductionplanmomjobnumberbeforeshow1handler';
import { Modalcontainer3328ljckwhbasicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2Handler } from '../../viewmodels/handlers/basicformviewmodelmomproductionplanmomproductionplanmomjobnumberbeforeshow2handler';
import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJCKWH-0uzv-component_ljckwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository },
        Modalcontainer3328ljckwhLangService,
        { provide: NAMESPACE, useValue: 'LJCKWH-0uzv-component_ljckwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3328ljckwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3328ljckwhBasicFormViewmodelUIState },
        LJCKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer3328ljckwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomWarehouseIdMomWarehouseIdMomWarehouseNameClearHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhmomProductionPlanMomProductionPlanmomJobNumberBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhbasicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3328ljckwhbasicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2Handler, multi: true },
        ]
})
export class Modalcontainer3328ljckwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu')
    momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu: LookupGridComponent;
            
    @ViewChild('momHandledBy_MomHandledBy_Name_c1219947_5ohh')
    momHandledBy_MomHandledBy_Name_c1219947_5ohh: LookupGridComponent;
            
    @ViewChild('momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm')
    momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer3328ljckwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3328ljckwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu', this.momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu);
        this.componentManagerService.appendControl('momHandledBy_MomHandledBy_Name_c1219947_5ohh', this.momHandledBy_MomHandledBy_Name_c1219947_5ohh);
        this.componentManagerService.appendControl('momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm', this.momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momProductionPlanMomProductionPlanMomJobNumber1a70566c4udmLookupPicking = (data) => {
        return this.viewModel.basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_3328_ljckwh_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_3328_ljckwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseNameb031b2218nquDialogTitle = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nquQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomHandledByMomHandledByNamec12199475ohhDialogTitle = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momHandledBy_MomHandledBy_Name_c1219947_5ohh/dialogTitle", this.lang, "");
    momHandledBy_MomHandledBy_Name_c1219947_5ohh_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momHandledBy_MomHandledBy_Name_c1219947_5ohh/placeHolder", this.lang, "");
    momHandledBy_MomHandledBy_Name_c1219947_5ohhQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomProductionPlanMomProductionPlanmomJobNumber1a70566c4udmDialogTitle = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm/dialogTitle", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udmQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momDocumentTime_db28df15_fguk_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_DateBox/momDocumentTime_db28df15_fguk/placeHolder", this.lang, "");
    momDocumentType_42b3c8fb_0kk1EnumData = [
        {
            "name": this.langService.transform("modalcontainer_3328_ljckwh_EnumField/momDocumentType_42b3c8fb_0kk1/enumData/2", this.lang, "正常出库"),
            "value": "2"
        }
    ];
    momDocumentType_42b3c8fb_0kk1_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_EnumField/momDocumentType_42b3c8fb_0kk1/placeHolder", this.lang, "");
    momOutCode_f2eb51de_fiyp_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_TextBox/momOutCode_f2eb51de_fiyp/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero_PlaceHolder = this.langService.transform("modalcontainer_3328_ljckwh_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero/placeHolder", this.lang, "");
}