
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

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLSYMGJGZJYHHBRepository } from '../../models/dgmomglsymgjgzjyhhbrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMGJGZJYHHBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");

    momNumber_3aade9bf_v0ct_PlaceHolder = this.langService.transform("NumericBox/momNumber_3aade9bf_v0ct/placeHolder", this.lang, "");
    momNumber3aade9bfV0ctTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momReplacementTime_b623e712_xvrz_PlaceHolder = this.langService.transform("DateBox/momReplacementTime_b623e712_xvrz/placeHolder", this.lang, "");
    momReturnTime_beaad287_04kf_PlaceHolder = this.langService.transform("DateBox/momReturnTime_beaad287_04kf/placeHolder", this.lang, "");
    momRealReturnTime_6a9ebd8b_t2vu_PlaceHolder = this.langService.transform("DateBox/momRealReturnTime_6a9ebd8b_t2vu/placeHolder", this.lang, "");
    momReplaceReturnState_f2bb595e_vursEnumData = [
        {
            "name": this.langService.transform("EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/0", this.lang, "更换"),
            "value": "0"
        },
        {
            "name": this.langService.transform("EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/1", this.lang, "归还"),
            "value": "1"
        },
        {
            "name": this.langService.transform("EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/2", this.lang, "报废"),
            "value": "2"
        }
    ];
    momReplaceReturnState_f2bb595e_vurs_PlaceHolder = this.langService.transform("EnumField/momReplaceReturnState_f2bb595e_vurs/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomType_3a2a3509_qew9_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomType_3a2a3509_qew9/placeHolder", this.lang, "");
    momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs_PlaceHolder = this.langService.transform("TextBox/momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs/placeHolder", this.lang, "");
    momCreateEdit_LastChangedBy_9901c6fc_zj53_PlaceHolder = this.langService.transform("TextBox/momCreateEdit_LastChangedBy_9901c6fc_zj53/placeHolder", this.lang, "");
    momReplacement_1d3d87f2_lpgc_PlaceHolder = this.langService.transform("TextBox/momReplacement_1d3d87f2_lpgc/placeHolder", this.lang, "");
    momReplaceReason_80ed5890_28yu_PlaceHolder = this.langService.transform("TextBox/momReplaceReason_80ed5890_28yu/placeHolder", this.lang, "");
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9_PlaceHolder = this.langService.transform("TextBox/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9/placeHolder", this.lang, "");
    momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j_PlaceHolder = this.langService.transform("TextBox/momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j/placeHolder", this.lang, "");
    momProcessUser_MomProcessUser_Name_508b26f9_ffa1_PlaceHolder = this.langService.transform("TextBox/momProcessUser_MomProcessUser_Name_508b26f9_ffa1/placeHolder", this.lang, "");
}