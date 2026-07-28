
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

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6126partouthistoryBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer6126partouthistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer6126partouthistoryBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer6126partouthistoryBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartOuthistory-3q3b-component_partouthistory_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository },
        Modalcontainer6126partouthistoryLangService,
        { provide: NAMESPACE, useValue: 'PartOuthistory-3q3b-component_partouthistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6126partouthistoryBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6126partouthistoryBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer6126partouthistoryBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer6126partouthistoryBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer6126partouthistoryBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6126partouthistoryLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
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
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_6126_partouthistory_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_6126_partouthistory_Section/basic-form-section/subTitle", this.lang, "");
    momDocumentType_64892d15_4lpxEnumData = [
        {
            "name": this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/enumData/0", this.lang, "正常入库"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/enumData/2", this.lang, "正常出库"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/enumData/3", this.lang, "退库"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/enumData/4", this.lang, "报损入库"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/enumData/5", this.lang, "报溢入库"),
            "value": "5"
        }
    ];
    momDocumentType_64892d15_4lpx_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_EnumField/momDocumentType_64892d15_4lpx/placeHolder", this.lang, "");
    momOutCode_d591f2ca_0xyv_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momOutCode_d591f2ca_0xyv/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor/placeHolder", this.lang, "");
    momHandledBy_MomHandledBy_Name_9503d16d_gs6r_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momHandledBy_MomHandledBy_Name_9503d16d_gs6r/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt_PlaceHolder = this.langService.transform("modalcontainer_6126_partouthistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt/placeHolder", this.lang, "");
}